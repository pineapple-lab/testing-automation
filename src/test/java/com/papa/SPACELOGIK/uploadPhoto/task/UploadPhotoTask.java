package com.papa.SPACELOGIK.uploadPhoto.task;

import com.papa.SPACELOGIK.uploadPhoto.pom.UploadPhotoPO;

public class UploadPhotoTask {
    UploadPhotoPO po = new UploadPhotoPO();
    public void uploadImage(String pathAsset){
        po.clickButtonOpenUploadPhotoModal();
        po.inputImage(pathAsset);
        po.clickSavePhoto();
    }
}
