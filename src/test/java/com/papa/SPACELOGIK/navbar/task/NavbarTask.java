package com.papa.SPACELOGIK.navbar.task;

import com.papa.SPACELOGIK.navbar.pom.NavbarPO;

public class NavbarTask {
    NavbarPO po = new NavbarPO();

    public void goSubMenu(String menu, String subMenu){
        po.clickButtonNavBar(menu);
        po.clickButtonNavBar(subMenu);
    }

    public void clickNavBarButton(String menu){
        po.clickButtonNavBar(menu);
    }
}
