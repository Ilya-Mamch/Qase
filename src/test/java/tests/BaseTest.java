package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import pages.ModalCreateProject;
import pages.ProjectPage;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class BaseTest {

    LoginPage loginPage;
    ProjectPage projectPage;
    ModalCreateProject modalCreateProject;


    @BeforeMethod
    public void setUP() {
        Configuration.browser = "chrome";
        Configuration.baseUrl = "https://app.qase.io";
        Configuration.timeout = 5000;
        Configuration.clickViaJs = true; // все клики JS
        Configuration.headless = false; // запуск браузера без графического интерфейса
//        Configuration.browserSize = "200x200";
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        Configuration.browserCapabilities = options;

        loginPage = new LoginPage();
        projectPage = new ProjectPage();
        modalCreateProject = new ModalCreateProject();

        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
        );
    }

    @AfterMethod
    public void tearDawn() {
        if (getWebDriver() != null) {
            getWebDriver().quit();
        }
    }
}
