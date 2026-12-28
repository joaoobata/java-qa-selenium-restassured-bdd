package br.com.joaoobata.qa.steps;

import br.com.joaoobata.qa.pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1366,768", "--no-sandbox");
        driver = new ChromeDriver(options);
        loginPage = new LoginPage(driver);
    }

    @Dado("que estou na página de login do SauceDemo")
    public void abrirPaginaLogin() {
        loginPage.open();
    }

    @Quando("informo o usuário {string} e a senha {string}")
    public void informarCredenciais(String usuario, String senha) {
        loginPage.authenticate(usuario, senha);
    }

    @Entao("devo ser direcionado para o catálogo com título {string}")
    public void validarCatalogo(String tituloEsperado) {
        assertTrue(driver.getCurrentUrl().contains("/inventory.html"));
        assertEquals(tituloEsperado, loginPage.getInventoryTitle());
    }

    @Entao("devo visualizar a mensagem de erro {string}")
    public void validarErro(String mensagemEsperada) {
        assertTrue(loginPage.getErrorMessage().contains(mensagemEsperada));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
