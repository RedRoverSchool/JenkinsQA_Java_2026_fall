package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

public class OrganizationFolderConfigurationPage extends BasePage {

    private final By descriptionTextID = By.id("view-message");

    @FindBy(tagName = "textarea")
    private WebElement descriptionField;
    @FindBy(xpath = "//div[text()='Display Name']/following-sibling::div/input")
    private WebElement displayNameField;
    @FindBy(xpath = "//button[@name='Submit']")
    private WebElement submitButton;

    public OrganizationFolderConfigurationPage(WebDriver driver) {
        super(driver);
    }

    public OrganizationFolderConfigurationPage addDescription(String description) {
        descriptionField.clear();
        descriptionField.sendKeys(description);

        getWait10().until(ExpectedConditions.textToBePresentInElementValue(descriptionField, description));

        return this;
    }

    public OrganizationFolderConfigurationPage addDisplayName(String displayName) {
        displayNameField.clear();
        displayNameField.sendKeys(displayName);

        getWait10().until(ExpectedConditions.textToBePresentInElementValue(displayNameField, displayName));

        return this;
    }

    public OrganizationFolderPage clickSaveButton() {
        submitButton.click();

        getWait10().until(ExpectedConditions.visibilityOfElementLocated(descriptionTextID));

        return new OrganizationFolderPage(getDriver());
    }
}
