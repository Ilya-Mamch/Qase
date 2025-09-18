package wrappers;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.checked;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class RadioButton {

    public RadioButton() {
    }

    public void select(String labelText) {
        SelenideElement label = $x(String.format("//label[span[normalize-space(text())='%s']]", labelText))
                .shouldBe(visible);
        label.click();
        label.$("input[type='radio']").shouldBe(checked);
    }
}

