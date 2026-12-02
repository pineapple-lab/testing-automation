package com.papa.SPACELOGIK.toast.task;

import com.papa.SPACELOGIK.toast.pom.ToastPO;

public class ToastTask {
    ToastPO po = new ToastPO();

    public String getToastText(){
        return po.getTextGenericToast();
    }
}
