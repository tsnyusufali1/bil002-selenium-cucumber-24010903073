package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.InventoryPage;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.support.DriverManager;

public class InventorySteps {

    private final LoginPage loginPage = new LoginPage(DriverManager.getDriver());
    private final InventoryPage inventoryPage = new InventoryPage(DriverManager.getDriver());

    @Given("kullanıcı standart hesapla giriş yapmıştır")
    public void kullaniciGirisYapmistir() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertEquals("Products", inventoryPage.getTitle());
    }

    @When("kullanıcı sırt çantasını sepete ekler")
    public void sirtCantasiniSepeteEkler() {
        inventoryPage.addBackpackToCart();
    }

    @When("kullanıcı sırt çantasını sepetten çıkarır")
    public void sirtCantasiniSepettenCikarir() {
        inventoryPage.removeBackpackFromCart();
    }

    @When("kullanıcı çıkış yapar")
    public void kullaniciCikisYapar() {
        inventoryPage.logout();
    }

    @Then("sepet rozeti {string} göstermeli")
    public void sepetRozetiGostermeli(String adet) {
        assertEquals(adet, inventoryPage.getCartBadgeText());
    }

    @Then("sepet rozeti boş olmalı")
    public void sepetRozetiBosOlmali() {
        assertTrue(inventoryPage.isCartBadgeEmpty());
    }
}
