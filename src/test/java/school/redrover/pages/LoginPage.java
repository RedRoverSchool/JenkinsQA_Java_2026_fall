package school.redrover.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "j_username")
    private WebElement userName;
    @FindBy(name = "j_password")
    private WebElement userPassword;
    @FindBy(id = "remember_me")
    private WebElement rememberMeCheckbox;

    public String getUsernameValue() {
        return userName.getAttribute("value");
    }

    public String getPasswordValue() {
        return userPassword.getAttribute("value");
    }

    public boolean isRememberMeCheckboxDisplayed() {
        try {
            return getWait5().until(ExpectedConditions.visibilityOf(rememberMeCheckbox)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
