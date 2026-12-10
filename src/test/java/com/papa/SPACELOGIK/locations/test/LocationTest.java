package com.papa.SPACELOGIK.locations.test;

import com.papa.SPACELOGIK.base.BaseTest;
import com.papa.SPACELOGIK.client.task.ClientTask;
import com.papa.SPACELOGIK.locations.data.LocationData;
import com.papa.SPACELOGIK.locations.task.LocationTask;
import com.papa.SPACELOGIK.search.task.RePeopleSearchTask;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class LocationTest extends BaseTest {
    LocationTask location = new LocationTask();
    ClientTask client = new ClientTask();
    RePeopleSearchTask search = new RePeopleSearchTask();
    @DisplayName("Create full location success - test001")
    @Test
    @Tag("regresion")
    public void testCreateFullLocationSuccess(){
        int quantityCreate = 2;
        String clientName = "GlobalEnterprises";
        errors.runSafely(()->{
            authTask.enterSystem(URL);
            authTask.fillFormLoginAndEnter(authData.emailGuruTransaction, authData.password);
            search.search(clientName);
            client.goInternalClientView(clientName);
            for (int i = 1; i<=quantityCreate; i++) {
                LocationData locationData = LocationData.random(data).build();
                location.createLocation(locationData);
                console.printProgress("Progress",i, quantityCreate);
            }
        });
    }
}
