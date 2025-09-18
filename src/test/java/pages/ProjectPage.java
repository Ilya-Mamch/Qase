package pages;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProjectPage {

    public ProjectPage openPage() {
        open("/projects");
        $(byText("Create new project")).shouldBe(visible);
        return this;
    }

    public ProjectPage waitTillOpened() {
        $(byText("Create new project")).shouldBe(visible);
        return this;
    }

    public ModalCreateProject openModalProject() {
        $(byText("Create new project")).shouldBe(visible).click();
        return new ModalCreateProject().waitModal();
    }

    public void createProject() {
        $(byText("Create new project")).click();
    }

    public ProjectPage deleteProject(String project) {
        $(byText(project))
                .ancestor("tr")
                .find("button[aria-label='Open action menu']")
                .shouldBe(appear) // ждем пока элемент появится в DOM и станет видимым
                .click();
        $("[data-testid='remove']")
                .shouldBe(appear)
                .click();
        $x("//span[text()='Delete project']")
                .shouldBe(appear)
                .click();
        $(byText(project)).shouldNot(exist); // ждем что элемент полностью пропал со страницы
        return this;
    }

    public ProjectPage projectIsCreated(String projectName) {
        $x(String.format("//aside//header//h2[normalize-space()='%s']", projectName))
                .shouldBe(visible);
        return this;
    }

    public ProjectPage projectDelete(String projectName) {
        $(byText(projectName)).shouldNot(exist);
        return this;
    }

    public ProjectPage createdProjectOpened(String projectButton) {
        $x(String.format("//button[.//span[normalize-space()='%s']]", projectButton)).shouldBe(visible);
        return this;
    }

}
