package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BaseConfigurationPage;
import school.redrover.pages.components.HealthMetricsComponent;

import static org.openqa.selenium.support.ui.ExpectedConditions.attributeToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

public class FolderConfigurationPage extends BaseConfigurationPage {

    @FindBy(name = "_.displayNameOrNull")
    private WebElement displayNameField;
    @FindBy(name = "Submit")
    private WebElement saveButton;
    @FindBy(css = "button.advanced-button")
    private WebElement healthMetricsButton;
    @FindBy(css = "button.jenkins-button.apply-button")
    private WebElement applyButton;
    @FindBy(css = "input[name='_.recursive']")
    private WebElement recursiveCheckbox;
    @FindBy(xpath = "//textarea[contains(@name, 'description')]")
    private WebElement descriptionField;

    public FolderConfigurationPage(WebDriver driver) {
        super(driver);
    }

    public FolderConfigurationPage setDisplayName(String displayName) {
        displayNameField.sendKeys(displayName);

        return this;
    }

    public FolderProjectPage clickSaveButton() {
        WebElement saveBtn = getWait5().until(elementToBeClickable(saveButton));
        saveBtn.click();
        getWait5().until(ExpectedConditions.stalenessOf(saveBtn));

        return new FolderProjectPage(getDriver());
    }

    public HealthMetricsComponent openHealthMetricsSection() {

        if (!isHealthMetricsExpanded()) {
            getWait5().until(elementToBeClickable(healthMetricsButton)).click();
            getWait5().until(attributeToBe(healthMetricsButton, "data-expanded", "true"));
        }

        return new HealthMetricsComponent(getDriver());
    }

    private boolean isHealthMetricsExpanded() {
        return "true".equals(healthMetricsButton.getDomAttribute("data-expanded"));
    }
//    public HealthMetricsComponent openHealthMetricsSection() {
//        if(getDriver().findElement(By.xpath("//button[@data-expanded='true']")).isDisplayed())
//        {
//            return new HealthMetricsComponent(healthMetricsButton, getDriver());
//        }
//        getWait5().until(elementToBeClickable(healthMetricsButton)).click();
//
//        return new HealthMetricsComponent(healthMetricsButton, getDriver());
//    }

    public boolean isConfigurationPageOpened() {
        return getWait5().until(ExpectedConditions.urlMatches(".*/configure/?$"));
    }

    public boolean isRecursiveCheckboxSelected() {
        return recursiveCheckbox.isSelected();
    }

    public String getHealth() {
        return getDriver().findElement(By.id("48-65-61-6c-74-68-20-6d-65-74-72-69-63-73")).getText();
    }

    public FolderConfigurationPage addDescription(String description) {
        descriptionField.clear();
        descriptionField.sendKeys(description);

        return this;
    }

    public FolderConfigurationPage clickApplyButton() {
        applyButton.click();

        return this;
    }
}
