package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Managed;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import task.LoginSteps;

public class LoginStepsDef {

    @Managed
    WebDriver driver;

    LoginSteps loginSteps;

    @Given("que me encuentro en la pagina de login de Saucedemo")
    public void que_me_encuentro_en_la_pagina_de_login_de_Saucedemo() {
        loginSteps = new LoginSteps(driver);
        loginSteps.openPage();
    }

    @When("inicio sesion con las credenciales user: {string} y password: {string}")
    public void inicio_sesion_con_las_credenciales_user_y_password(String user, String password) {
        loginSteps.typeUser(user);
        loginSteps.typePassword(password);
        loginSteps.login();
    }

    @Then("valido aparezca el titulo de {string}")
    public void valido_aparezca_el_titulo_de(String expectedTitle) {
        Assert.assertEquals(expectedTitle, loginSteps.getTitle());
    }
}
