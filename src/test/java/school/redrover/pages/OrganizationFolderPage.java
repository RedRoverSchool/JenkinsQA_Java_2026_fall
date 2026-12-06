package school.redrover.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import school.redrover.pages.common.BasePage;

public class OrganizationFolderPage extends BasePage {
    public OrganizationFolderPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[text()='Configure']/ancestor::a")
    private WebElement sidePanelConfigureLink;

    @FindBy(xpath = "//div[@class='jenkins-app-bar']//h1")
    private WebElement displayNameText;

    @FindBy(id = "view-message")
    private WebElement descriptionText;

    public OrganizationFolderConfigurationPage openConfigure() {
        sidePanelConfigureLink.click();
        return new OrganizationFolderConfigurationPage(getDriver());
    }

    public String getDisplayNameText () {
         return displayNameText.getText();
    }

    public String getDescriptionText () {
        return descriptionText.getText();
    }
}
