package com.papa.SPACELOGIK.client.test;

import com.papa.SPACELOGIK.base.BaseTest;
import com.papa.SPACELOGIK.client.data.ClientData;
import com.papa.SPACELOGIK.client.task.ClientTask;
import com.papa.SPACELOGIK.locations.data.LocationData;
import com.papa.SPACELOGIK.locations.task.LocationTask;
import com.papa.SPACELOGIK.search.task.RePeopleSearchTask;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class ClientTest extends BaseTest {
    ClientTask clientTask   = new ClientTask();
    LocationTask locationTask = new LocationTask();
    RePeopleSearchTask search = new RePeopleSearchTask();
    @DisplayName("Create draft client success - test001")
    @Test
    @Tag("regresion")
    public void testCreateDraftClientSuccess(){
        int quantityCreate = 1;
        errors.runSafely(()->{
            authTask.enterSystem(URL);
            authTask.fillFormLoginAndEnter(authData.emailGuruTransaction, authData.password);
            for (int i = 1; i<=quantityCreate; i++) {
                ClientData client = ClientData.random(data).build();
                console.print("Email", client.getEmail());
                console.print("Company name", client.getCompanyName());
                clientTask.createClientDrafSucessfully(client, client.getImage(), client.password, client.address);
                clientTask.goDraftTab();
                search.search(client.getCompanyName());
                clientTask.assertionAvaiableNewClientCard(client.getCompanyName(), client);
                console.printProgress("Progress",i, quantityCreate);
            }
        });
    }
    @DisplayName("Create full client success - test002")
    @Test
    @Tag("regresion")
    public void testCreateFullClientSuccess(){
        int quantityCreate = 2;
        errors.runSafely(()->{
            authTask.enterSystem(URL);
            authTask.fillFormLoginAndEnter(authData.emailGuruTransaction, authData.password);
            for (int i = 1; i<=quantityCreate; i++) {
                ClientData client = ClientData.random(data).build();
                LocationData location = LocationData.random(data).build();
                console.print("Email", client.getEmail());
                console.print("Company name", client.getCompanyName());
                console.print("Location name", location.getLocationName());
                if (i>=2){
                    clientTask.goClientsView();
                }
                clientTask.createClientAndLocation(client, location, client.getImage(), client.password);
                search.search(client.getCompanyName());
                clientTask.assertionAvaiableNewClientCard(client.getCompanyName(), client);
                clientTask.goInternalClientView(client.getCompanyName());
                search.search(location.getLocationName());
                locationTask.assertionAvailableNewLocationCard(location.getLocationName(), location);
                console.printProgress("Progress",i, quantityCreate);
            }
        });
    }
}
