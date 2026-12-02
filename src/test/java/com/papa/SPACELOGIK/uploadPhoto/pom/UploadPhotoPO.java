package com.papa.SPACELOGIK.uploadPhoto.pom;

import com.papa.core.action.ElementActions;

public class UploadPhotoPO {
    ElementActions action = new ElementActions();
    private final static String BUTTON_UPLOADPHOTO_OPEN = "//button[text()='Edit']";
    private final static String INPUT_PHOTO = "input[name='filepond']";
    private final static String BUTTON_PHOTO_SAVE = "//button[text()='Upload']";

    public void clickButtonOpenUploadPhotoModal(){
        action.click(BUTTON_UPLOADPHOTO_OPEN);
    }
    public void inputImage(String filePath){
        action.uploadFile(INPUT_PHOTO, filePath);
    }
    public void clickSavePhoto(){
        action.click(BUTTON_PHOTO_SAVE);
    }
}
