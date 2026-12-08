package com.papa.SPACELOGIK.auth.task;

import com.papa.SPACELOGIK.auth.pom.AuthPO;
import com.papa.core.verification.CustomAssertions;

public class AuthTask {
    private AuthPO auth = new AuthPO();
    CustomAssertions assertion = new CustomAssertions();
    public void enterSystem(String url){
        auth.navigateToSystem(url);
    }
    public void fillFormLoginAndEnter(String email, String password){
        auth.enterEmail(email);
        auth.enterPassword(password);
        auth.clickButtonLogin();
    }
    public void assertionPageLink(String expectedLink){
        assertion.assertPageUrl(expectedLink);
    }
}
