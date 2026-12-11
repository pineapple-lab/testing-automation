package com.papa.SPACELOGIK.client.task;
import com.papa.SPACELOGIK.client.data.ClientData;
import com.papa.SPACELOGIK.client.pom.ClientPO;
import com.papa.SPACELOGIK.locations.data.LocationData;
import com.papa.SPACELOGIK.locations.task.LocationTask;
import com.papa.SPACELOGIK.uploadPhoto.task.UploadPhotoTask;
import com.papa.core.verification.CustomAssertions;

public class ClientTask {
    ClientPO po = new ClientPO();
    CustomAssertions assertion = new CustomAssertions();
    UploadPhotoTask taskPhoto = new UploadPhotoTask();
    LocationTask taskLocation = new LocationTask();
    public void goInternalClientView(String client){
        po.waitTimeOut(5);
        po.clickCardClient(client);
    }
    public void goDraftTab(){
        po.clickTabDraft();
    }
    public void goClientsView(){
        po.clickClientsMenu();
    }
    public void goCorporateAccountCreateForm(){
        po.clickButtonNewClient();
        po.clickCorporateAccount();
    }
    public void fillStep1FormCreateCorporateAccount(ClientData client, String pathAsset){
        po.inputCompanyName(client.getCompanyName());
        po.clickSelectIndustry();
        po.clickOptionIndustry(client.getIndustry());
        taskPhoto.uploadImage(pathAsset);
    }
    public void fillStep2FormCreateCorporateAccount(ClientData client, String password){
        po.inputNameClient(client.getName());
        po.inputLnameClient(client.getLastName());
        po.clickSelectSalutation();
        po.clickOptionSalutation(client.getSalutation());
        po.inputTitle(client.getTitle());
        po.inputEmail(client.getEmail());
        po.inputPassword(password);
        po.inputConfirmPassword(password);
        po.waitGoogleFunction();
        po.inputMobile(client.getMobile());
        po.inputPhone(client.getPhone());
        po.inputAdress(client.address);
        po.pressDownArrow();
        po.pressEnter();
    }
    public void createClientDrafSucessfully(ClientData client, String pathAsset, String password, String address){
        goCorporateAccountCreateForm();
        po.clickButtonContinue();
        fillStep1FormCreateCorporateAccount(client, pathAsset);
        po.clickButtonContinue();
        fillStep2FormCreateCorporateAccount(client, password);
        po.clickButtonContinueAndSave();
        po.clickButtonCreateClient();
    }
    public void createClientAndLocation(ClientData client, LocationData location, String pathAsset, String password)
    {   goCorporateAccountCreateForm();
        po.clickButtonContinue();
        fillStep1FormCreateCorporateAccount(client, pathAsset);
        po.clickButtonContinue();
        fillStep2FormCreateCorporateAccount(client, password);
        po.clickButtonContinueAndSave();
        taskLocation.createLocation(location);
        po.clickButtonCreateClient();
    }
    public void assertionAvaiableNewClientCard(String companyName, ClientData client){
        assertion.assertTextEquals(po.selectCompanyName(companyName), client.getCompanyName());
    }
    public void assertionToast(String toastText, String expectedText){
        assertion.assertTextEquals(toastText, expectedText);
    }
}
