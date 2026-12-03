package com.papa.SPACELOGIK.locations.task;

import com.papa.SPACELOGIK.client.pom.ClientPO;
import com.papa.SPACELOGIK.guru.pom.AssignGuruPO;
import com.papa.SPACELOGIK.guru.pom.CreateGuruPO;
import com.papa.SPACELOGIK.guru.task.AssignGuruTask;
import com.papa.SPACELOGIK.locations.pom.LocationPO;
import com.papa.SPACELOGIK.uploadPhoto.task.UploadPhotoTask;

public class LocationTask {
    LocationPO poLocation = new LocationPO();
    ClientPO poClient = new ClientPO();
    AssignGuruTask  taskAssignGuru = new AssignGuruTask();
    UploadPhotoTask taskPhoto = new UploadPhotoTask();
    public void goNewLocationForm(){
        poClient.clickCardClient();
        poLocation.clickNewLocationButton();
    }
    public void fillFormLocationStep1(){
        poLocation.inputNameLocation();
        poLocation.clickSelectMapCenter();
        poLocation.clickMapCenterOption();
        poLocation.clickSelectFrom();
        poLocation.clickSelectFromOption();
        poLocation.inputAddress();
        taskPhoto.uploadImage();
    }
    public void fillFormLocationStep2(){
        poLocation.inputCurrentrsf();
        poLocation.inputAnticipatedRsf();
        poLocation.clickOpenExpirationCalendar();
        poLocation.clickExpirationCalendarOption();
        poLocation.clickOpenOccupationCalendar();
        poLocation.clickOccupationCalendarOption();
        poLocation.inputAtOccupancy();
    }
    public void fillFormLocationStep3(){
        poLocation.clickConstructionOption();
        poLocation.clickFurnitureOption();
        poLocation.inputAnnualIncreases();
        poLocation.inputDiscountRate();
    }

    public void createLocation(){
        goNewLocationForm();
        fillFormLocationStep1();
        poLocation.clickContinue();
        fillFormLocationStep2();
        poLocation.clickContinue();
        fillFormLocationStep3();
        poLocation.clickContinue();
        taskAssignGuru.assignAllGuruRol();
        poLocation.clickSaveLocation();
    }

}
