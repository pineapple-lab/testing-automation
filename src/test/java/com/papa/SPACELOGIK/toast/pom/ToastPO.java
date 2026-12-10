package com.papa.SPACELOGIK.toast.pom;

import com.papa.core.action.ElementActions;
import com.papa.core.action.WaitActions;

public class ToastPO {
    ElementActions action = new ElementActions();
    WaitActions wait = new WaitActions();
    private static final String TOAST_GENERIC = "//section[@class='Toastify']//text()";
    public String getTextGenericToast(){
        wait.waitForAttached(TOAST_GENERIC);
        return action.getText(TOAST_GENERIC);
    }
}
