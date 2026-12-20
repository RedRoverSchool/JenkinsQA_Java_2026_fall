package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

public class StatusPage extends BasePage {
    private final By mainHeading = By.xpath("//h1");
    private final By description = By.xpath("//*[@id='description']");
    private final By configureLink = By.cssSelector("a[href$=configure]");
    private final By descriptionContent = By.id("description-content");
    private final By editDescriptionLink = By.id("description-link");
    private final By descriptionTextarea = By.id("description-textarea");
    private final By descriptionSaveButton = By.cssSelector("#bottom-sticker button.jenkins-button--primary");

    @FindBy(xpath = "//a[@data-build-success='Build scheduled']")
    private WebElement buildNowButton;
    @FindBy(xpath = "//div[@id='jenkins-build-history']//a[@tooltip='Success']")
    private WebElement circleLogoSuccessBuild;

    public StatusPage(WebDriver driver) {
        super(driver);
    }

    public String getMainHeading() {
        return getDriver().findElement(mainHeading).getText();
    }

    public String getDescription() {
        return getDriver().findElement(description).getText();
    }

    public HomePage goToHomePage(){
        getWait10().until(ExpectedConditions.elementToBeClickable(By.id("jenkins-head-icon"))).click();

        return new HomePage(getDriver());
    }

    public PipelineConfigurationPage openConfigurationPage() {
        getDriver().findElement(By.cssSelector("a[href$=configure]")).click();

        return new PipelineConfigurationPage(getDriver());
    }

    public FreestyleConfigurationPage openFreestyleConfigurationPage(){
        getDriver().findElement(By.xpath("//a[contains(@class, 'task-link') and contains(@href, 'configure')]")).click();

        return new FreestyleConfigurationPage(getDriver());
    }

    public String getDescriptionText() {
        return getWait5().until(
                ExpectedConditions.visibilityOfElementLocated(descriptionContent)).getText();
    }

    public StatusPage clickEditDescription() {
        getWait5().until(ExpectedConditions.elementToBeClickable(editDescriptionLink)).click();

        return this;
    }

    public StatusPage inputDescription(String text) {
        getDriver().findElement(descriptionTextarea).sendKeys(text);

        return this;
    }

    public StatusPage clickSaveDescription() {
        getDriver().findElement(descriptionSaveButton).click();

        return this;
    }

    public String getDescriptionLinkText() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(editDescriptionLink)).getText();
    }

    public StatusPage clearDescriptionText() {
        getWait5().until(ExpectedConditions.elementToBeClickable(descriptionTextarea)).clear();

        return this;
    }

    public StatusPage waitForDescriptionText(String text) {
        getWait5().until(ExpectedConditions.textToBePresentInElementLocated(descriptionContent, text));

        return this;
    }

    public StatusPage clickBuildNow() {
        getWait5().until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href$='/build?delay=0sec']"))).click();

        return this;
    }

    public boolean isConfigureLinkDisplayed() {
        return getWait5().until(
                ExpectedConditions.visibilityOfElementLocated(configureLink)).isDisplayed();
    }
  
    public StatusPage waitForBuildHistory() {
        getWait10().until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("jenkins-build-history")));
        return this;
    }

    public String getWarningText() {
        getWait10().until(ExpectedConditions.visibilityOfElementLocated(By.className("permalinks-header")));
        getWait10().until(ExpectedConditions.visibilityOfElementLocated(By.className("warning")));

        return getDriver().findElement(By.className("warning")).getAttribute("innerText");
    }

    public boolean isWarningGone() {
        try {
            return getWait5().until(ExpectedConditions.invisibilityOfElementLocated(By.className("warning")));
        } catch (Exception e) {
            return true;
        }
    }

    public ConsoleOutputPage clickCircleLogoSuccessBuild() {
        getWait10().until(ExpectedConditions.elementToBeClickable(circleLogoSuccessBuild)).click();
        return new ConsoleOutputPage(getDriver()).waitForPageToLoad();
    }

    public boolean isEnableButtonDisplayed() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.id("enable-project"))).isDisplayed();
    }

    public String getDisabledMessageText() {
        return getDriver().findElement(By.cssSelector("form[method='post']")).getText();
    }

    public StatusPage clickEnableButton() {
        getDriver().findElement(By.name("Submit")).click();

        return this;
    }

    public boolean isTaskBuildNowDisplayed() {
        return getWait10().until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Build Now"))).isDisplayed();
    }
}
