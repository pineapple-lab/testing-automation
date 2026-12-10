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
    private final static String RADIO_WIDTH_PRIMARY_OPTION = "";
    private final static String RADIO_WIDTH_PRIMARY_INPUT = "";
    private final static String RADIO_WIDTH_SECONDARY_OPTION = "";
    private final static String RADIO_WIDTH_SECONDARY_INPUT = "";
    private final static String BUTTON_ADD_ROOM = "";
    private final static String INPUT_ROOM_NAME = "";
    private final static String RADIO_ROOM_TYPE_OPTION = "";
    private final static String RADIO_LIGHT_OPTION = "";
    private final static String INPUT_QUANTITY = "";
    private final static String BUTTON_SAVE_ROOM = "";
    private final static String BUTTON_CREATE_PROGRAM = "";


    public void waitForTimeOut(int time){
        wait.waitSeconds(time);
    }
}
