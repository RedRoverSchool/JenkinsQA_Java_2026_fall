package school.redrover.pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import school.redrover.pages.LoginPage;
import school.redrover.pages.common.BaseComponent;

public class MenuJenkinsUserComponent extends BaseComponent {

    private final WebDriver driver;

    public MenuJenkinsUserComponent(WebDriver driver, WebElement userMenu) {
        super(userMenu);
        this.driver = driver;
    }

    public LoginPage signOut() {
        Actions actions = new Actions(driver);
        actions.moveToElement(getElement()).perform();
        driver.findElement(By.cssSelector("a[href='/logout']")).click();
        return new LoginPage(driver);
    }

}

