package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private final String USER_FIELD_CSS = "[name=email]";
    private final String PASSWORD_FIELD_XPATH = "//*[@name='password']";
    private final String ERROR_MESSAGE = "//small";

    private final SelenideElement USER = $("name=email]");

    public LoginPage openPage() {
        open("/login");
        return this;
    }

    public ProjectPage login(String user, String password) {
        $(USER_FIELD_CSS).setValue(user);
        $x(PASSWORD_FIELD_XPATH).setValue(password).submit();
        return new ProjectPage();
        //$ -> driver.findElement()
        //$$ -> driver.findElements()
        //  setValue = clear -> sendKeys
    }

    public LoginPage checkErrorMessage(String error) {
        $x(ERROR_MESSAGE).shouldHave(text(error));
        return this;
    }
}
