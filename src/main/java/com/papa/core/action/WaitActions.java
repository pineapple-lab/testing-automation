package com.papa.core.action;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.papa.core.browser.instance.PlaywrightManager;
import io.qameta.allure.Step;

import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class WaitActions {

    private static final double DEFAULT_TIMEOUT_MS = 30_000;

    private Page getPage() {
        return PlaywrightManager.getPage();
    }

    // ---------- Tiempo fijo ----------
    @Step("Esperar {seconds} s")
    public void waitSeconds(double seconds) {
        getPage().waitForTimeout(seconds * 1000);
    }

    @Step("Esperar {millis} ms")
    public void waitMillis(double millis) {
        getPage().waitForTimeout(millis);
    }

    // ---------- Estado del elemento ----------
    @Step("Esperando que el elemento sea visible: '{selector}'")
    public void waitForVisible(String selector) {
        waitForVisible(selector, DEFAULT_TIMEOUT_MS);
    }

    @Step("Esperando que el elemento sea visible: '{selector}' (timeout {timeoutMs} ms)")
    public void waitForVisible(String selector, double timeoutMs) {
        getPage().locator(selector).first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(timeoutMs));
    }

    @Step("Esperando que el elemento esté oculto o no exista: '{selector}'")
    public void waitForHidden(String selector) {
        getPage().locator(selector).first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando que el elemento exista en el DOM: '{selector}'")
    public void waitForAttached(String selector) {
        getPage().locator(selector).first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.ATTACHED)
                .setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando que el elemento sea removido del DOM: '{selector}'")
    public void waitForDetached(String selector) {
        getPage().locator(selector).first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.DETACHED)
                .setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando que el elemento esté habilitado: '{selector}'")
    public void waitForEnabled(String selector) {
        assertThat(getPage().locator(selector))
                .isEnabled(new LocatorAssertions.IsEnabledOptions().setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando que el elemento esté deshabilitado: '{selector}'")
    public void waitForDisabled(String selector) {
        assertThat(getPage().locator(selector))
                .isDisabled(new LocatorAssertions.IsDisabledOptions().setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando que '{selector}' tenga {count} elementos")
    public void waitForCount(String selector, int count) {
        assertThat(getPage().locator(selector))
                .hasCount(count, new LocatorAssertions.HasCountOptions().setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando que '{selector}' tenga el atributo '{attr}' = '{value}'")
    public void waitForAttribute(String selector, String attr, String value) {
        assertThat(getPage().locator(selector))
                .hasAttribute(attr, value, new LocatorAssertions.HasAttributeOptions().setTimeout(DEFAULT_TIMEOUT_MS));
    }

    // ---------- Texto ----------
    @Step("Esperando elemento '{selector}' con el texto: '{text}'")
    public void waitForText(String selector, String text) {
        getPage().locator(selector)
                .filter(new Locator.FilterOptions().setHasText(text))
                .first()
                .waitFor(new Locator.WaitForOptions().setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando que desaparezca el texto '{text}' en: '{selector}'")
    public void waitForTextToDisappear(String selector, String text) {
        getPage().locator(selector)
                .filter(new Locator.FilterOptions().setHasText(text))
                .first()
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.HIDDEN)
                        .setTimeout(DEFAULT_TIMEOUT_MS));
    }

    // ---------- URL y carga de página ----------
    @Step("Esperando a que la URL coincida con: '{urlPattern}'")
    public void waitForUrl(String urlPattern) {
        getPage().waitForURL(urlPattern, new Page.WaitForURLOptions().setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando a que la URL contenga: '{fragment}'")
    public void waitForUrlContains(String fragment) {
        getPage().waitForURL(Pattern.compile(".*" + Pattern.quote(fragment) + ".*"),
                new Page.WaitForURLOptions().setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando estado de carga: {state}")
    public void waitForLoadState(LoadState state) {
        getPage().waitForLoadState(state);
    }

    @Step("Esperando a que la red esté inactiva (networkidle)")
    public void waitForNetworkIdle() {
        getPage().waitForLoadState(LoadState.NETWORKIDLE);
    }

    // ---------- Red (se ejecuta la acción que dispara la request) ----------
    @Step("Esperando respuesta de: '{urlPattern}'")
    public Response waitForResponse(String urlPattern, Runnable action) {
        return getPage().waitForResponse(urlPattern,
                new Page.WaitForResponseOptions().setTimeout(DEFAULT_TIMEOUT_MS), action);
    }

    @Step("Esperando request a: '{urlPattern}'")
    public Request waitForRequest(String urlPattern, Runnable action) {
        return getPage().waitForRequest(urlPattern,
                new Page.WaitForRequestOptions().setTimeout(DEFAULT_TIMEOUT_MS), action);
    }

    // ---------- Eventos ----------
    @Step("Esperando una nueva pestaña/popup")
    public Page waitForPopup(Runnable action) {
        return getPage().waitForPopup(action);
    }

    @Step("Esperando una descarga")
    public Download waitForDownload(Runnable action) {
        return getPage().waitForDownload(action);
    }

    // ---------- JS y condiciones propias ----------
    @Step("Esperando condición JS: '{expression}'")
    public void waitForFunction(String expression) {
        getPage().waitForFunction(expression, null,
                new Page.WaitForFunctionOptions().setTimeout(DEFAULT_TIMEOUT_MS));
    }

    @Step("Esperando una condición personalizada (timeout {timeoutMs} ms)")
    public void waitUntil(BooleanSupplier condition, long timeoutMs, long pollMs) {
        long end = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < end) {
            if (condition.getAsBoolean()) return;
            getPage().waitForTimeout(pollMs);
        }
        throw new RuntimeException("La condición no se cumplió en " + timeoutMs + " ms");
    }
}
