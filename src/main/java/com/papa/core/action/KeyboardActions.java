package com.papa.core.action;

import com.microsoft.playwright.Page;
import com.papa.core.browser.instance.PlaywrightManager;

public class KeyboardActions {

    private Page page() {
        return PlaywrightManager.getPage();
    }
    public void pressKey(String key) {
        page().keyboard().press(key);
    }
    public void typeText(String text) {
        page().keyboard().type(text);
    }
    public void typeDelay(String text, double delayMs) {
        page().keyboard().type(text, new com.microsoft.playwright.Keyboard.TypeOptions().setDelay(delayMs));
    }
    public void insertText(String text) {
        page().keyboard().insertText(text);
    }
    public void hold(String key)    { page().keyboard().down(key); }
    public void release(String key) { page().keyboard().up(key); }
    public void pressKeySelector(String selector, String key) {
       page().locator(selector).press(key);
    }
    public void typeTextSequentialy(String selector, String text) {
        page().locator(selector).pressSequentially(text);
    }
}