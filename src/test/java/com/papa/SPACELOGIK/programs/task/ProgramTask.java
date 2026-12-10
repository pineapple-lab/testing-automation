package com.papa.SPACELOGIK.programs.task;

import com.papa.SPACELOGIK.client.data.ClientData;
import com.papa.SPACELOGIK.locations.pom.LocationPO;
import com.papa.SPACELOGIK.navbar.task.NavbarTask;
import com.papa.SPACELOGIK.programs.data.ProgramData;
import com.papa.SPACELOGIK.programs.pom.ProgramPO;
import com.papa.core.verification.CustomAssertions;

import java.util.List;

public class ProgramTask {
    ProgramPO poProgram = new ProgramPO();
    LocationPO poLocation = new LocationPO();
    NavbarTask navbarTask= new NavbarTask();
    CustomAssertions assertion = new CustomAssertions();
    public void goProgramMenu(String locationName){
        poLocation.clickCardLocation(locationName);
        navbarTask.goSubMenu("Space", "Programs");
        poProgram.waitForTimeOut(5);
    }
    public void goAutoOfficeForm(){
        poProgram.clickNewSpaceProgram();
        poProgram.clickOptionAutoOffice();
        poProgram.clickContinue();
    }
    public void createRoom(ProgramData program){
        poProgram.clickAddRoom();
        poProgram.typeRoomName(program.getRoomName());
        poProgram.clickRoomType();
        poProgram.clickSelectRoomSize();
        poProgram.clickSelectRoomSizeOption();
        poProgram.clickLightOption();
        poProgram.typeQuantity(program.getQuantity());
        poProgram.clickSaveRoom();
    }
    public void setupProgram(ProgramData program){
        poProgram.typeProgramName(program.getProgramName());
        poProgram.clickSelectIndustry();
        poProgram.waitForTimeOut(1);
        poProgram.clickSelectIndustryOption();
        poProgram.clickConstructionOption();
        poProgram.clickFurnitureOption();
        poProgram.clickWidthOption("72");
        poProgram.clickWidthOption("48");
    }
    public void createProgram(ProgramData program){
        goAutoOfficeForm();
        setupProgram(program);
        createRoom(program);
        poProgram.clickCreateProgram();
        poProgram.waitForTimeOut(8);
    }
    public void assertionAvaiableNewProgram(String programName, ProgramData program){
        assertion.assertTextEquals(poProgram.selectProgramName(programName), program.getProgramName());
    }
    public void assertionToast(String toastText, String expectedText){
        assertion.assertTextEquals(toastText, expectedText);
    }
}
