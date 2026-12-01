package com.papa.SPACELOGIK.toast;

import com.papa.core.action.ElementActions;

public class ToastPO {
    ElementActions action = new ElementActions();
    private static final String TOAST_GENERIC = "//section[@class='Toastify']//text() ";
    public String getTextGenericToast(){
        return action.getText(TOAST_GENERIC);
    }
}
