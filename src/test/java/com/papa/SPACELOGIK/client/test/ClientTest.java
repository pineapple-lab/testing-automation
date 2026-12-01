package com.papa.SPACELOGIK.client.test;

import com.papa.SPACELOGIK.base.BaseTest;
import com.papa.SPACELOGIK.client.data.ClientData;
import com.papa.SPACELOGIK.client.task.ClientTask;
import com.papa.SPACELOGIK.guru.data.CreateGuruData;
import com.papa.SPACELOGIK.guru.task.CreateGuruTask;
import com.papa.SPACELOGIK.search.task.RePeopleSearchTask;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class ClientTest extends BaseTest {
    ClientTask clientTask   = new ClientTask();
    RePeopleSearchTask search = new RePeopleSearchTask();
    @DisplayName("Create draft client success - test001")
    @Test
    @Tag("regresion")
    public void testCreateDraftClientSuccess(){
        int quantityCreate = 1;
        run.runSafely(()->{
            authTask.enterSystem(URL);
            authTask.fillFormLoginAndEnter(authData.emailGuruTransaction, authData.password);
            for (int i = 1; i<=quantityCreate; i++) {
                ClientData client = ClientData.random(data).build();
                console.printEmail(client.getEmail());
                clientTask.createClientDrafSucessfully(client, client.getImage(), client.password, client.address);
                assertion.assertTextEquals(toast.getToastText(), client.TEXT_TOAST_SUCCESS_CLIENT_DRAFT);
                search.searchCreateGuru(client.getEmail());
                console.printProgress("Progress",i, quantityCreate);
            }
        });
    }
}
