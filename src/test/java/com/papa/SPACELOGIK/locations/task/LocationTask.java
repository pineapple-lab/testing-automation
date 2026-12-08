package com.papa.SPACELOGIK.locations.task;


import com.papa.SPACELOGIK.guru.task.AssignGuruTask;
import com.papa.SPACELOGIK.locations.data.LocationData;
import com.papa.SPACELOGIK.locations.pom.LocationPO;
import com.papa.core.verification.CustomAssertions;

public class LocationTask {
    LocationPO poLocation = new LocationPO();
    AssignGuruTask  taskAssignGuru = new AssignGuruTask();
    CustomAssertions assertions = new CustomAssertions();
    public void goNewLocationForm(){
        poLocation.clickNewLocationButton();
    }
    public void fillFormLocationStep1(LocationData data){
        poLocation.inputNameLocation(data.getLocationName());
        poLocation.clickSelectMapCenter();
        poLocation.clickMapCenterOption();
        poLocation.clickSelectFrom();
        poLocation.clickSelectFromOption();
        poLocation.inputAddress(data.address);
        poLocation.pressDownArrow();
        poLocation.pressEnter();
    }
    public void fillFormLocationStep2(LocationData data){
        poLocation.inputCurrentrsf(data.getRsf());
        poLocation.inputAnticipatedRsf(data.getRsf());
        poLocation.clickOpenExpirationCalendar();
        poLocation.waitCalendarExpirationDay(data.getExpirationDate());
        poLocation.clickExpirationCalendarOption(data.getExpirationDate());
        poLocation.waitTimeOut(2);
        poLocation.clickOpenOccupationCalendar();
        poLocation.waitCalendarOccupationDay(data.getOccupationDate());
        poLocation.clickOccupationCalendarOption(data.getOccupationDate());
        poLocation.inputAtOccupancy(data.getAtOccupancy());
        poLocation.pressTab();
    }
    public void fillFormLocationStep3(LocationData data){
        poLocation.clickConstructionOption(data.getConstructionQuality());
        poLocation.clickFurnitureOption(data.getFurnitureQuality());
        poLocation.inputAnnualIncreases(data.getAnnualIncreases());
        poLocation.inputDiscountRate(data.getDiscountRate());
    }

    public void createLocation(LocationData data){
        goNewLocationForm();
        fillFormLocationStep1(data);
        poLocation.clickContinue();
        fillFormLocationStep2(data);
        poLocation.clickContinue();
        fillFormLocationStep3(data);
        poLocation.clickContinue();
        taskAssignGuru.assignAllGuruRol();
        poLocation.clickSaveLocation();
    }
    public void assertionAvailableNewLocationCard(String locationName, LocationData location){
        assertions.assertTextEquals(poLocation.selectLocationName(locationName), locationName);
    }

}
