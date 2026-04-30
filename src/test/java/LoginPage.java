import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {
    // Локатор: Имя пользователя
    private final SelenideElement usernameField = $("#username");
    // Локатор: Пароль
    private final SelenideElement passwordField = $("[name='password']");
    // Локатор: Кнопка входа
    private final SelenideElement loginButton = $("button[type='submit']");
    // Локатор: Кнопка выхода
    private final SelenideElement logoutButton = $(".mb-3");
    // Локатор: body
    private final SelenideElement body = $("body");

    public void openPage() {
        String URL = "https://qa-stand-login.inzhenerka.tech/login";
        Selenide.open(URL);
    }
    // Методы для работы с этими элементами

    public void setUsername(String username) {
        // Ввод имени пользователя
        usernameField.setValue(username);
    }

    public void setPassword(String password) {
        // Ввод пароля
        passwordField.setValue(password);
    }

    public void login() {
        // Нажатие кнопки входа
        loginButton.click();
    }

    public void logout() {
        // Нажатие кнопки выхода
        logoutButton.click();
    }

    public void findText(String text) {
        // Нажатие кнопки выхода
        body.shouldHave(Condition.text(text));
    }
}


