package school.redrover.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrganizationFolderPage extends BasePage{
    public OrganizationFolderPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[text()='Configure']/ancestor::a")
    private WebElement sidePanelConfigureLink;

    public OrganizationFolderConfigurationPage openConfigure() {
        sidePanelConfigureLink.click();
        return new OrganizationFolderConfigurationPage(getDriver());
    }
}
