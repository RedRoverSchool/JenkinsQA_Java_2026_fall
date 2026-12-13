package school.redrover.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

public class CreateUserPage extends BasePage {
    public CreateUserPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "username")
    private WebElement usernameField;
    @FindBy(name = "password1")
    private WebElement passwordField;
    @FindBy(name = "password2")
    private WebElement confirmPasswordField;
    @FindBy(name = "fullname")
    private WebElement fullnameField;
    @FindBy(name = "email")
    private WebElement emailField;
    @FindBy(css = ".jenkins-submit-button")
    private WebElement submitButton;


    public CreateUserPage enterUsername(String username) {
        getWait5().until(ExpectedConditions.visibilityOf(usernameField)).sendKeys(username);
        return this;
    }

    public CreateUserPage enterPassword(String password) {
        passwordField.sendKeys(password);
        confirmPasswordField.sendKeys(password);
        return this;
    }

    public CreateUserPage enterFullName(String fullname) {
        fullnameField.sendKeys(fullname);
        return this;
    }

    public CreateUserPage enterEmail(String email) {
        emailField.sendKeys(email);
        return this;
    }

    public UsersPage clickCreateButton() {
        submitButton.click();
        return new UsersPage(getDriver());
    }
}
