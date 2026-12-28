package school.redrover.pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import school.redrover.pages.LoginPage;
import school.redrover.pages.common.BaseElementComponent;

public class MenuJenkinsUserComponent extends BaseElementComponent {

    public MenuJenkinsUserComponent(WebDriver driver, WebElement element) {
        super(driver, element);
    }

    public LoginPage signOut() {
        Actions actions = new Actions(getDriver());
        actions.moveToElement(getElement()).perform();
        getDriver().findElement(By.cssSelector("a[href='/logout']")).click();
        return new LoginPage(getDriver());
    }

}

