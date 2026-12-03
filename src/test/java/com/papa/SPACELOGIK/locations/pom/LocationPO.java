package com.papa.SPACELOGIK.locations.pom;

import com.papa.core.action.ElementActions;

public class LocationPO {
    ElementActions actions = new ElementActions();
    private final static String BUTTON_NEW_LOCATION = "//button[text()='New location']";
    private final static String INPUT_NAME_LOCATION = "input[placeholder = 'Name this location']";
    private final static String RADIOBUTTON_REPLACE = ".selected-lease-option";
    private final static String RADIOBUTTON_NEW = "//p[text()='New company lease or location']/../..2";
    private final static String SELECT_MAPCENTER = "//span[text()='Map center']/following-sibling::div";
    private final static String SELECT_MAPCENTER_OTPION = "//p[text()='1 mile']/..";
    private final static String SELECT_FROM = "//span[text()='From']/following-sibling::div";
    private final static String SELECT_FROM_OPTION = "//p[text()='Current location']/..";
    private final static String INPUT_ADDRESS = "//p[text()='Address']/following-sibling::input";
    private final static String BUTTON_CONTINUE = "//button[text()='Continue']";
    private final static String INPUT_CURRENTRSF = "input[placeholder = 'Estimated RSF']";
    private final static String INPUT_ANTICIPATEDRSF  = "input[placeholder = 'RSF']";
    private final static String CALENDAR_EXPIRATION_OPEN = "//p[contains(.,'lease expiration date')]/following-sibling::div//button";
    private final static String CALENDAR_EXPIRATION_OPTION = "//button[text()='3']";
    private final static String CALENDAR_OCCUPATION_OPEN = "//p[contains(.,'occupation date')]/following-sibling::div//button";
    private final static String CALENDAR_OCCUPATION_OPTION = "//button[text()='3']";
    private final static String INPUT_ATOCCUPANCY = "//p[contains(.,'At occupancy')]/following-sibling::div/input[@id='inputNumber']";
    private final static String INPUT_STARTINGYEAR2 = "//p[contains(.,'year 2')]/following-sibling::div/input[@id='inputNumber']";
    private final static String INPUT_STARTINGYEAR3 = "//p[contains(.,'year 3')]/following-sibling::div/input[@id='inputNumber']";
    private final static String INPUT_STARTINGYEAR4 = "//p[contains(.,'year 4')]/following-sibling::div/input[@id='inputNumber']";
    private final static String INPUT_STARTINGYEAR5 = "//p[contains(.,'year 5')]/following-sibling::div/input[@id='inputNumber']";
    private final static String INPUT_STARTINGYEAR6 = "//p[contains(.,'year 6')]/following-sibling::div/input[@id='inputNumber']";
    private final static String SELECT_CONSTRUCTION_OTPION = "//h3[contains(.,'Construction')]/../following-sibling::div//span[@data-index='0' and contains(@class,'MuiSlider-markActive')]";
    private final static String SELECT_FURNITURE_OPTION = "//h3[contains(.,'Furniture')]/../following-sibling::div//span[@data-index='0' and contains(@class,'MuiSlider-markActive')]";
    private final static String INPUT_ANNUALINCREASES = "//h3[contains(.,'Annual')]/../following-sibling::div/input[@id='inputNumber']";
    private final static String INPUT_DISCOUNTRATE = "//h3[contains(.,'Discount')]/../following-sibling::div/input[@id='inputNumber']";
    private final static String BUTTON_SAVE_LOCATION = "//button[text()='Save location ']";

    public void clickNewLocationButton(){
        actions.click(BUTTON_NEW_LOCATION);
    }
    public void clickContinue(){
        actions.click(BUTTON_CONTINUE);
    }
    public void inputNameLocation(String nameLocation){
        actions.type(INPUT_NAME_LOCATION, nameLocation);
    }
    public void clickRadioButtonReplace(){
        actions.click(RADIOBUTTON_REPLACE);
    }
    public void clickRadioButtonNew(){
        actions.click(RADIOBUTTON_NEW);
    }
    public void clickSelectMapCenter(){
        actions.click(SELECT_MAPCENTER);
    }
    public void clickMapCenterOption(){
        actions.click(SELECT_MAPCENTER_OTPION);
    }
    public void clickSelectFrom(){
        actions.click(SELECT_FROM);
    }
    public void clickSelectFromOption(){
        actions.click(SELECT_FROM_OPTION);
    }
    public void inputAddress(String address){
        actions.typeSlowly(INPUT_ADDRESS, address);
    }
    public void inputCurrentrsf(String currentRsf){
        actions.type(INPUT_CURRENTRSF, currentRsf);
    }
    public void inputAnticipatedRsf(String anticipatedRsf){
        actions.type(INPUT_ANTICIPATEDRSF, anticipatedRsf);
    }
    public void clickOpenExpirationCalendar(){
        actions.click(CALENDAR_EXPIRATION_OPEN);
    }
    public void clickExpirationCalendarOption(){
        actions.click(CALENDAR_EXPIRATION_OPTION);
    }
    public void clickOpenOccupationCalendar(){
        actions.click(CALENDAR_OCCUPATION_OPEN);
    }
    public void clickOccupationCalendarOption(){
        actions.click(CALENDAR_OCCUPATION_OPTION);
    }
    public void inputAtOccupancy(String atOccupancy){
        actions.type(INPUT_ATOCCUPANCY, atOccupancy);
    }
    public void inputStartingYear2(String year2){
        actions.type(INPUT_STARTINGYEAR2, year2);
    }
    public void inputStartingYear3(String year3){
        actions.type(INPUT_STARTINGYEAR3, year3);
    }
    public void inputStartingYear4(String year4){
        actions.type(INPUT_STARTINGYEAR4, year4);
    }
    public void inputStartingYear5(String year5){
        actions.type(INPUT_STARTINGYEAR5, year5);
    }
    public void inputStartingYear6(String year6){
        actions.type(INPUT_STARTINGYEAR6, year6);
    }
    public void clickConstructionOption(){
        actions.click(SELECT_CONSTRUCTION_OTPION);
    }
    public void clickFurnitureOption(){
        actions.click(SELECT_FURNITURE_OPTION);
    }
    public void inputAnnualIncreases(String annualIncreases){
        actions.type(INPUT_ANNUALINCREASES, annualIncreases);
    }
    public void inputDiscountRate(String discountRate){
        actions.type(INPUT_DISCOUNTRATE, discountRate);
    }
    public void clickSaveLocation(){
        actions.click(BUTTON_SAVE_LOCATION);
    }
}

