package com.papa.SPACELOGIK.guru.pom;

import com.papa.core.action.ElementActions;

public class AssignGuruPO {
    ElementActions actions = new ElementActions();
    private static final String BUTTON_ASSIGN_TRANSACTIONGURU = "//p[text()='Transaction Guru']/../..//button";
    private static final String BUTTON_ASSIGN_CONSTRUCTIONGURU = "//p[text()='Construction Guru']/../..//button";
    private static final String BUTTON_ASSIGN_WORKPLACEGURU = "//p[text()='Workplace Guru']/../..//button";
    private static final String BUTTON_ASSIGN_TRANSACTIONASSISTANT = "//p[text()='Transaction Assistant']/../..//button";
    private static final String BUTTON_ASSIGN_ASSISTANT = "//p[text()='Assistant']/../..//button";
    private static final String BUTTON_CONFIRM_ASSIGN_GURU = "//div[@role='rowgroup']/div[2]//button[text()='Assign']";
    private static final String BUTTON_DELETE_ASSIGN_GURU = ".generic-button.delete";
    private static String BUTTON_REPLEACE_GURU (String rol){
        return "//p[text()='"+rol+"']/../..//button[text()='Replace Guru']";
    }

    public void clickAssignTransactionGuru(){
        actions.click(BUTTON_ASSIGN_TRANSACTIONGURU);
    }
    public void clickAssignConstructionGuru(){
        actions.click(BUTTON_ASSIGN_CONSTRUCTIONGURU);
    }
    public void clickAssignWorkplaceGuru(){
        actions.click(BUTTON_ASSIGN_WORKPLACEGURU);
    }
    public void clickAssignTransactionAssistant(){
        actions.click(BUTTON_ASSIGN_TRANSACTIONASSISTANT);
    }
    public void clickAssignAssistant(){
        actions.click(BUTTON_ASSIGN_ASSISTANT);
    }
    public void clickConfirmAssignGuru(){
        actions.click(BUTTON_CONFIRM_ASSIGN_GURU);
    }
    public void clickDeleteAssignGuru(){
        actions.click(BUTTON_DELETE_ASSIGN_GURU);
    }
    public void clickRepleaceAssignGuru(String rol){
        actions.click(BUTTON_REPLEACE_GURU(rol));
    }
}
