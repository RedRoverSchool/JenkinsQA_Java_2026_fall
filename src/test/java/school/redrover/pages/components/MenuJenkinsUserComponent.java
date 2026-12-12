package school.redrover.pages.components;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import school.redrover.pages.LoginPage;
import school.redrover.pages.common.BaseComponent;

public class MenuJenkinsUserComponent extends BaseComponent {
    @FindBy(css = "a[href='/logout']")
    private WebElement logoutButton;

    private final WebDriver driver;

    public MenuJenkinsUserComponent(WebDriver driver, WebElement userMenu) {
        super(userMenu);
        PageFactory.initElements(driver, this);
        this.driver = driver;
    }

    public LoginPage signOut() {
        Actions actions = new Actions(driver);
        actions.moveToElement(getElement()).perform();
        logoutButton.click();
        return new LoginPage(driver);
    }

}

