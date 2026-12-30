package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import school.redrover.pages.common.BaseConfigurationPage;
import school.redrover.pages.components.QuestionMarkContentComponent;

import java.util.List;

public class PipelineConfigurationPage extends BaseConfigurationPage {

    private final By descriptionField = By.name("description");
    private final By saveButton = By.xpath("//button[@value='Save']");
    private final By applyButton = By.name("Apply");
    private final By triggerSection = By.xpath("//section[div[contains(@class, 'jenkins-section__title') " +
            "and normalize-space()='Triggers']]");

    @FindBy(css = ".jenkins-bottom-app-bar__shadow--stuck")
    private WebElement saveApplyAppBar;
    @FindBy(css = ".jenkins-section button.advancedButton")
    private WebElement advancedDropdown;
    @FindBy(css = "input[name='hasCustomQuietPeriod'] + label")
    private WebElement quietPeriodCheckBox;
    @FindBy(css = "input[name='quiet_period']")
    private WebElement quietPeriodInput;
    @FindBy(css = "input[checkurl$='checkDisplayNameOrNull']")
    private WebElement displayNameInput;
    @FindBy(xpath = "//input[@name='quiet_period']/ancestor::div[contains(@class,'jenkins-form-item')]/descendant::div[@class='error']")
    private WebElement quietPeriodErrorMessage;
    @FindBy(xpath = "//span[normalize-space()='Advanced']/ancestor::button")
    private WebElement leftSideBarAdvanced;
    @FindBy(xpath = "//span[normalize-space()='Pipeline']/ancestor::button")
    private WebElement leftSideBarPipeline;
    @FindBy(css = "a[aria-label='Help for feature: Display Name'] > span")
    private WebElement questionMarkDisplayName;
    @FindBy(css = "a[aria-label='Help for feature: Quiet period'] > span")
    private WebElement questionMarkQuietPeriod;
    @FindBy(xpath = "//a[@aria-label='Help for feature: Display Name']/ancestor::div[contains(@class, 'jenkins-form-item')]//div[@class='help'][not(p[@class='jenkins-spinner'])]")
    private WebElement questionMarkDisplayNameContent;
    @FindBy(xpath = "//a[@aria-label='Help for feature: Quiet period']/ancestor::div[contains(@class, 'jenkins-form-item')]//div[@class='help'][not(p[@class='jenkins-spinner'])]")
    private WebElement questionMarkQuietPeriodContent;
    @FindBy (css = "label[data-title='Disabled']")
    private WebElement disableProjectButton;

    public PipelineConfigurationPage(WebDriver driver) {
        super(driver);
    }

    public PipelineConfigurationPage addDescription(String description) {
        getWait2().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[normalize-space(.)='Configure']")));
        getDriver().findElement(descriptionField).sendKeys(description);

        return this;
    }

    public PipelineConfigurationPage clickApplyButton() {
        getWait10().until(ExpectedConditions.elementToBeClickable(applyButton)).click();

        return this;
    }

    public StatusPage clickSaveButton() {
        getDriver().findElement(saveButton).click();

        //Wait until the Status Page is loaded
        getWait2().until(ExpectedConditions.visibilityOfElementLocated(By.id("description-link")));

        return new StatusPage(getDriver());
    }

    public PipelineConfigurationPage selectHelloWorldScriptFromSample() {
        getWait2().until(ExpectedConditions.visibilityOfElementLocated(By.id("workflow-editor-samples")));
        Select select = new Select(getDriver().findElement(By.id("workflow-editor-samples")));
        select.selectByValue("hello");

        // ACE вставляет скрипт асинхронно — ждём, пока текст появится в редакторе
        getWait10().until(ExpectedConditions.textToBePresentInElementLocated(
                By.className("ace_content"), "Hello World"));

        return this;
    }

    public List<String> getTextFromScript() {
        return getDriver().findElements(By.className("ace_string")).stream()
                .map(WebElement::getText)
                .map(s -> s.replaceAll("^'|'$", ""))
                .toList();
    }

    public String getNotificationText() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='notification-bar']/span"))).getText();
    }

    public PipelineConfigurationPage clickOnLeftSideBarAdvanced() {
        getWait5().until(ExpectedConditions.elementToBeClickable(leftSideBarAdvanced)).click();

        return this;
    }

    public PipelineConfigurationPage clickOnLeftSideBarPipeline() {
        getWait5().until(ExpectedConditions.elementToBeClickable(leftSideBarPipeline)).click();

        return this;
    }

    public PipelineConfigurationPage openAdvancedDropdown() {
        getWait5().until(ExpectedConditions.invisibilityOf(saveApplyAppBar));
        advancedDropdown.click();

        return this;
    }

    public PipelineConfigurationPage clickOnQuestionMarkIconDisplayName() {
        getWait2().until(ExpectedConditions.elementToBeClickable(questionMarkDisplayName)).click();

        return this;
    }

    public PipelineConfigurationPage clickOnQuestionMarkIconQuietPeriod() {
        getWait2().until(ExpectedConditions.elementToBeClickable(questionMarkQuietPeriod)).click();

        return this;
    }

    public PipelineConfigurationPage setQuietPeriod(String seconds) {
        getWait2().until(ExpectedConditions.elementToBeClickable(quietPeriodCheckBox))
                .click();

        quietPeriodInput.clear();
        quietPeriodInput.sendKeys(seconds, Keys.TAB);

        return this;
    }

    public String getQuietPeriod() {
        return quietPeriodInput.getDomProperty("value");
    }

    public PipelineConfigurationPage setDisplayName(String displayName) {
        WebElement displayNameField = getWait2().until(ExpectedConditions.visibilityOf(displayNameInput));
        displayNameField.clear();
        displayNameField.sendKeys(displayName, Keys.TAB);

        return this;
    }

    public String getQuietPeriodError() {
        return getWait2().until(ExpectedConditions.visibilityOf(quietPeriodErrorMessage)).getText();
    }

    public QuestionMarkContentComponent getAdvancedQuestionMarkDisplayNameContent() {
        WebElement help = getWait2().until(
                ExpectedConditions.visibilityOf(questionMarkDisplayNameContent));

        return new QuestionMarkContentComponent(getDriver(), help);
    }

    public QuestionMarkContentComponent getAdvancedQuestionMarkQuietPeriodContent() {
        WebElement help = getWait2().until(ExpectedConditions.visibilityOf(questionMarkQuietPeriodContent));

        return new QuestionMarkContentComponent(getDriver(), help);
    }

    public By getTriggerBlock(String triggerName) {
        return By.xpath("//label[contains(normalize-space(.), '" + triggerName + "')]"
                + "/ancestor::div[contains(@class, 'help-sibling') "
                + "or contains(@class, 'jenkins-checkbox-help-wrapper')][1]");
    }

    public boolean isTriggerSectionDisplayed() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(triggerSection)).isDisplayed();
    }

    public boolean isTriggerCheckboxPresent(String triggerName) {
        return !getDriver().findElement(getTriggerBlock(triggerName))
                .findElements(By.xpath(".//input[@type='checkbox']")).isEmpty();
    }

    public boolean isTriggerHelpIconPresent(String triggerName) {
        return !getDriver().findElement(getTriggerBlock(triggerName))
                .findElements(By.xpath(".//a[contains(@class, 'jenkins-help-button')]")).isEmpty();
    }

    public PipelineConfigurationPage checkAllTrigger(String triggerName) {
        WebElement block = getWait5().until(
                ExpectedConditions.visibilityOfElementLocated(getTriggerBlock(triggerName)));
        WebElement label = block.findElement(By.tagName("label"));
        new Actions(getDriver()).scrollToElement(label).scrollByAmount(0, 300).perform();
        getWait5().until(ExpectedConditions.elementToBeClickable(label)).click();
        getWait5().until(ExpectedConditions.elementToBeSelected(
                block.findElement(By.xpath(".//input[@type='checkbox']"))));

        return this;
    }

    public boolean isTriggerChecked(String triggerName) {
        WebElement block = getWait5().until(
                ExpectedConditions.visibilityOfElementLocated(getTriggerBlock(triggerName)));

        return block.findElement(By.xpath(".//input[@type='checkbox']")).isSelected();
    }

    public PipelineConfigurationPage clickDisableButton() {
        getWait2().until(ExpectedConditions.elementToBeClickable(disableProjectButton))
                .click();

        return this;
    }
}

