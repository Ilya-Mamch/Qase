package pages;

import wrappers.RadioButton;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class ModalCreateProject {

    private final String USER_FIELD_CSS = "Create new project";
    private final String PROJECT_NAME_INPUT = "#project-name";
    private final String PROJECT_CODE_INPUT = "#project-code";
    private final String DESCRIPTION_TEXTAREA = "#description-area";
    private final RadioButton radioButton = new RadioButton();

    public ModalCreateProject waitModal() {
        $(byText("Create new project")).shouldBe(visible);
        $(PROJECT_NAME_INPUT).shouldBe(visible);
        $(PROJECT_CODE_INPUT).shouldBe(visible);
        $(DESCRIPTION_TEXTAREA).shouldBe(visible);
        $(byText("Create project")).shouldBe(visible, enabled);
        return this;
    }

    public ModalCreateProject fillingFields(String projectName, String projectCode, String projectDescription,
                                            String typeRadioButton) {
        $(PROJECT_NAME_INPUT).setValue(projectName);
        $(PROJECT_CODE_INPUT).setValue(projectCode);
        $(DESCRIPTION_TEXTAREA).setValue(projectDescription);
        radioButton.select(typeRadioButton);
        return this;
    }

    public ProjectPage clickCreateButton() {
        $(byText("Create project")).shouldBe(visible, enabled).click();
        return new ProjectPage();
    }

    public void clickCancelButton() {
        $(byText("Cancel")).shouldBe(visible, enabled).click();
    }

}
