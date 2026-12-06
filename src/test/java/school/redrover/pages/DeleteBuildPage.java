package school.redrover.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import school.redrover.pages.common.BasePage;

public class DeleteBuildPage extends BasePage {
    public DeleteBuildPage(WebDriver driver) {super(driver);}

    @FindBy(name = "Submit")
    private WebElement submit;

    public StatusPage clickSubmitButton(){
        submit.click();

        return new StatusPage(getDriver());
    }
}
