package school.redrover.pages.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import school.redrover.pages.HomePage;

import java.time.Duration;

public class BasePage extends BaseModel {

    public BasePage(WebDriver driver) {
        super(driver);

        PageFactory.initElements(getDriver(), this);
    }

    @FindBy(className = "app-jenkins-logo")
    private WebElement mainLogo;

    public HomePage gotoHomePage() {
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(mainLogo));
                mainLogo.click();

        return new HomePage(getDriver());
    }
}
