package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.InventoryPage;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.support.DriverManager;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage(DriverManager.getDriver());
    private final InventoryPage inventoryPage = new InventoryPage(DriverManager.getDriver());

    @Given("kullanıcı giriş sayfasındadır")
    public void kullaniciGirisSayfasindadir() {
        loginPage.open();
    }

    @When("kullanıcı {string} ve {string} bilgileriyle giriş yapar")
    public void kullaniciGirisYapar(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("ürünler sayfası görüntülenmeli")
    public void urunlerSayfasiGoruntulenmeli() {
        assertEquals("Products", inventoryPage.getTitle());
    }

    @Then("hata mesajı {string} içermeli")
    public void hataMesajiIcermeli(String beklenen) {
        assertTrue(loginPage.getErrorMessage().contains(beklenen));
    }

    @Then("giriş ekranına dönülmeli")
    public void girisEkraninaDonulmeli() {
        assertTrue(loginPage.isLoginButtonVisible());
    }
}
