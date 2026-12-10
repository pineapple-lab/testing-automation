package com.papa.SPACELOGIK.programs.test;

import com.papa.SPACELOGIK.base.BaseTest;
import com.papa.SPACELOGIK.client.task.ClientTask;
import com.papa.SPACELOGIK.locations.data.LocationData;
import com.papa.SPACELOGIK.locations.task.LocationTask;
import com.papa.SPACELOGIK.programs.task.ProgramTask;
import com.papa.SPACELOGIK.search.task.RePeopleSearchTask;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class ProgramTest extends BaseTest {
    ProgramTask program = new ProgramTask();
    RePeopleSearchTask search = new RePeopleSearchTask();
    ClientTask client = new ClientTask();
    @DisplayName("Create auto office program success - test001")
    @Test
    @Tag("regresion")
    public void testCreateFullAutoOfficeProgramSuccess(){
        int quantityCreate = 2;
        errors.runSafely(()->{
            String clientName = "GlobalEnterprises";
            String locatioName = "Kenley";
            authTask.enterSystem(URL);
            authTask.fillFormLoginAndEnter(authData.emailGuruTransaction, authData.password);
            search.search(clientName);
            client.goInternalClientView(clientName);
            search.search(locatioName);
            program.goProgramMenu(locatioName);
            for (int i = 1; i<=quantityCreate; i++) {
                console.printProgress("Progress",i, quantityCreate);
            }
        });
    }
}
