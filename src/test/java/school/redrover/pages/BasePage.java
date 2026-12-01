package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage extends BaseModel {

    public BasePage(WebDriver driver) {
        super(driver);

        PageFactory.initElements(getDriver(), this);
    }

    public HomePage gotoHomePage() {
        getDriver().findElement(By.className("app-jenkins-logo")).click();

        return new HomePage(getDriver());
    }
}
