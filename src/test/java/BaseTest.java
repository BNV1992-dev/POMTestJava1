import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {
    @BeforeAll
    public static void setUp() {
        Configuration.browser = "firefox";
    }

    protected LoginPage loginPage; // единый экземпляр для всех тестов

    @BeforeEach
    public void setupTest() {
        // Открытие страницы логина перед каждым тестом
        loginPage = new LoginPage(); // создаём один раз перед каждым тестом
        loginPage.openPage();
    }

    @AfterEach
    public void tearDownTest() {
        // Выход из системы после каждого теста
        loginPage.logout();
    }
}
