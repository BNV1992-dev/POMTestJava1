import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class InzhenerkaLoginTest extends BaseTest {
    @Test
    @DisplayName("Проверка логина админ")
    public void runLoginTestAdmin() {
        // OpenPage выполнен в @BeforeEach
        loginPage.setUsername("admin");
        loginPage.setPassword("admin123");
        loginPage.login();
        // logout выполнится в @AfterEach
    }
    @Test
    @DisplayName("Проверка логина юзер")
    public void runLoginTestUser() {
        // OpenPage выполнен в @BeforeEach
        loginPage.setUsername("user");
        loginPage.setPassword("user123");
        loginPage.login();
        loginPage.findText("Привет, user");
        // logout выполнится в @AfterEach
    }
}
