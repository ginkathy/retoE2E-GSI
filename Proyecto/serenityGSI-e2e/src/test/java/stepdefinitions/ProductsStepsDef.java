package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import task.ProductsSteps;
import net.thucydides.core.annotations.Managed;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class ProductsStepsDef {

    @Managed
    WebDriver driver;

    ProductsSteps productsSteps;

    @And("agrego el producto {string} al carrito de compras")
    public void agrego_el_producto_al_carrito_de_compras(String product) {
        if (productsSteps == null) productsSteps = new ProductsSteps(driver);
        productsSteps.clickAddCar(product);
    }

    @And("accedo al carrito para confirmar los productos agregados")
    public void accedo_al_carrito_para_confirmar_los_productos_agregadoss() {
        productsSteps.clickCar();
        productsSteps.clickCheckout();
    }

    @And("completo el formulario de compra con los datos {string} {string} {string}")
    public void completo_el_formulario_de_compra_con_los_datos(String name, String lastName, String zipCode) {
        productsSteps.typeName(name);
        productsSteps.typeLastName(lastName);
        productsSteps.typeZipCode(zipCode);
        productsSteps.clickContinue();
    }

    @Then("se visualiza el mensaje de confirmacion {string}")
    public void se_visualiza_el_mensaje_de_confirmacion(String message) {
        productsSteps.clickFinish();
        Assert.assertEquals(message, productsSteps.getMessageThank());
    }
}
