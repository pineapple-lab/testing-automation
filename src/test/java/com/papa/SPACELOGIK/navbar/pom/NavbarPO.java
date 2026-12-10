package com.papa.SPACELOGIK.navbar.pom;

import com.papa.core.action.ElementActions;

public class NavbarPO {
    ElementActions action = new ElementActions();
    private static String BUTTON_NAVBAR(String menu) {
        return "//p[text()='"+menu+"']";
    }
    public void clickButtonNavBar(String menu){
        action.click(BUTTON_NAVBAR(menu));
    }
}
