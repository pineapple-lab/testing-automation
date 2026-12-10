package com.papa.SPACELOGIK.programs.pom;

import com.papa.core.action.ElementActions;
import com.papa.core.action.WaitActions;

public class ProgramPO {
    ElementActions action = new ElementActions();
    WaitActions wait = new WaitActions();
    private final static String BUTTON_NEW_SPACE_PROGRAM = "//button[text()='New Space Program']";
    private final static String BUTTON_OPTION_AUTO_OFFICE = "//h3[text()='AutoOffice']/../../..";
    private final static String BUTTON_CONTINUE = "//button[text()='Continue']";
    private final static String INPUT_PROGRAM_NAME = "input[placeholder='Name this program']";
    private final static String SELECT_INDUSTRY = ".generic-select-container";
    private final static String SELECT_INDUSTRY_OPTION = "//p[text()='Accounting']/..";
    private final static String RADIO_CONSTRUCTION_OPTION = "//div[text()='Construction']/following-sibling::div[1]//label[text()='(2) Good']/..";
    private final static String RADIO_FURNITURE_OPTION = "//div[text()='Furniture']/following-sibling::div[1]//label[text()='(2) Good']/..";
    private static String RADIO_WIDTH_PRIMARYANDSECONDARY_OPTION(String widthPreference){return"//p[contains(.,'"+widthPreference+"')]/..";}
    private final static String RADIO_WIDTH_PRIMARY_INPUT = "//div[text()='Primary']/../label/input";
    private final static String RADIO_WIDTH_SECONDARY_INPUT = "//div[text()='Secondary']/../label/input";
    private final static String BUTTON_ADD_ROOM = "//button[text()='Add room']";
    private final static String INPUT_ROOM_NAME = "input[placeholder='Room name']";
    private final static String RADIO_ROOM_TYPE_OPTION = "//button[@value='Private Office(s)']";
    private final static String SELECT_ROOM_SIZE = "//span[text()='Room size']/../div";
    private final static String SELECT_ROOM_SIZE_OPTION = "//p[text()='10*10']/..";
    private final static String RADIO_LIGHT_OPTION = "//button[text()='Locate on windowline']";
    private final static String INPUT_QUANTITY = "//div[text()='Quantity']/div/div/input[@id='inputNumber']";
    private final static String BUTTON_SAVE_ROOM = "//button[text()='Save room']";
    private final static String BUTTON_CREATE_PROGRAM = "//button[text()='Create Program']";
    private static String TABLE_PROGRAM_NAME(String programName){ return "//span[text()='"+programName+"']";}
    public void waitForTimeOut(int time){
        wait.waitSeconds(time);
    }
    public void clickNewSpaceProgram(){
        action.click(BUTTON_NEW_SPACE_PROGRAM);
    }
    public void clickOptionAutoOffice(){
        action.click(BUTTON_OPTION_AUTO_OFFICE);
    }
    public void clickContinue(){
        action.click(BUTTON_CONTINUE);
    }
    public void typeProgramName(String programName){
        action.type(INPUT_PROGRAM_NAME, programName);
    }
    public void clickSelectIndustry(){
        action.click(SELECT_INDUSTRY);
    }
    public void clickSelectIndustryOption(){
        action.click(SELECT_INDUSTRY_OPTION);
    }
    public void clickConstructionOption(){
        action.click(RADIO_CONSTRUCTION_OPTION);
    }
    public void clickFurnitureOption(){
        action.click(RADIO_FURNITURE_OPTION);
    }
    public void clickWidthOption(String widthPreference){
        action.click(RADIO_WIDTH_PRIMARYANDSECONDARY_OPTION(widthPreference));
    }
    public void typeWidthPrimary(String widthPreference){
        action.type(RADIO_WIDTH_PRIMARY_INPUT, widthPreference);
    }
    public void typeWidthSecondary(String widthPreference){
        action.type(RADIO_WIDTH_SECONDARY_INPUT, widthPreference);
    }
    public void clickAddRoom(){
        action.click(BUTTON_ADD_ROOM);
    }
    public void typeRoomName(String roomName){
        action.type(INPUT_ROOM_NAME, roomName);
    }
    public void clickRoomType(){
        action.click(RADIO_ROOM_TYPE_OPTION);
    }
    public void clickSelectRoomSize(){
        action.click(SELECT_ROOM_SIZE);
    }
    public void clickSelectRoomSizeOption(){
        action.click(SELECT_ROOM_SIZE_OPTION);
    }
    public void clickLightOption(){
        action.click(RADIO_LIGHT_OPTION);
    }
    public void typeQuantity(String quantity){
        action.type(INPUT_QUANTITY, quantity);
    }
    public void clickSaveRoom(){
        action.click(BUTTON_SAVE_ROOM);
    }
    public void clickCreateProgram(){
        action.click(BUTTON_CREATE_PROGRAM);
    }
    public String selectProgramName(String programName){
        return action.getText(TABLE_PROGRAM_NAME(programName));
    }
    public void waitForProgram(String programName){
        wait.waitForVisible(TABLE_PROGRAM_NAME(programName));
    }
}
