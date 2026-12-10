package com.papa.SPACELOGIK.programs.task;

import com.papa.SPACELOGIK.locations.pom.LocationPO;
import com.papa.SPACELOGIK.navbar.task.NavbarTask;
import com.papa.SPACELOGIK.programs.pom.ProgramPO;

public class ProgramTask {
    ProgramPO poProgram = new ProgramPO();
    LocationPO poLocation = new LocationPO();
    NavbarTask navbarTask= new NavbarTask();

    public void goProgramMenu(String locationName){
        poLocation.clickCardLocation(locationName);
        navbarTask.goSubMenu("Space", "Programs");
        poProgram.waitForTimeOut(10);
    }
}
