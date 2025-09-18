package tests;

import config.Config;
import org.testng.annotations.Test;

public class ProjectTest extends BaseTest {

    @Test
    public void checkCreateProject() {
        String email = Config.get("user.email");
        String password = Config.get("user.password");

        loginPage.openPage() // открываем страницу авторизации
                .login(email, password); // вводим данные

        projectPage.waitTillOpened()
                .openModalProject()
                .fillingFields("QA31", "123", "1234", "Public")
                .clickCreateButton()
                .createdProjectOpened("Import"); // проверяем открыта ли страница
        projectPage.projectIsCreated("QA31"); // проверяем, создан ли проект
    }

    @Test
    public void checkDeleteProject() {
        String email = Config.get("user.email");
        String password = Config.get("user.password");

        loginPage.openPage()
                .login(email, password);
        projectPage.deleteProject("QA31")
                .projectDelete("QA31");
    }
}