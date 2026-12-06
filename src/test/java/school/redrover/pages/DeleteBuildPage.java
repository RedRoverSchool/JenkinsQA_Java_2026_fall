package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DeleteBuildPage extends BasePage{
    public DeleteBuildPage(WebDriver driver) {super(driver);}

    @FindBy(name = "Submit")
    private WebElement submit;

    public StatusPage clickSubmitButton(){
        submit.click();

        return new StatusPage(getDriver());
    }
}
