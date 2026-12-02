package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ManageJenkinsPage extends BasePage {

    public ManageJenkinsPage(WebDriver driver) {
        super(driver);
    }

    //----------------
    //----Locators----
    //----------------

    @FindBy(xpath = "//div[@class = 'jenkins-app-bar ']//*[@class = 'jenkins-input jenkins-search__input']")
    private WebElement searchSettingsField;

    @FindBy(xpath = "//*[@class = 'app-adminmonitor jenkins-alert jenkins-alert-danger ']")
    private WebElement warningsAlert;

    @FindBy(xpath = "//div[@class = 'app-adminmonitor-controls']//a[text() = 'View']")
    private WebElement viewButton;

    @FindBy(xpath = "//div[@class = 'app-adminmonitor-controls']//a[text() = 'Plugin manager']")
    private WebElement pluginManagerButton;

    @FindBy(xpath = "//*[@data-url = '/administrativeMonitor/jenkins.security.UpdateSiteWarningsMonitor/disable']")
    private WebElement dismissWarningsAlertButton;

    //----------------
    //----Methods----
    //----------------

    public ManageJenkinsPage openManage() {
        getDriver().findElement(By.cssSelector("a[href='/manage']")).click();
        return this;
    }

    public UsersPage openUsers() {
        getDriver().findElement(By.cssSelector("a[href='securityRealm/']")).click();
        return new UsersPage(getDriver());
    }
    public NodesPage openNodes() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[.//dt[normalize-space()='Nodes']]"))).click();
        return new NodesPage(getDriver());
    }

    public SecurityPage openSecurity() {
        WebElement securitySettings = getDriver().findElement(By.cssSelector("a[href='configureSecurity']"));
        new Actions(getDriver())
                .scrollToElement(securitySettings)
                .perform();
        securitySettings.click();
        return new SecurityPage(getDriver());
    }

    public ManageJenkinsPage clickSearchSettings() {
        getWait5().until(ExpectedConditions.visibilityOf(searchSettingsField));
        searchSettingsField.click();
        return this;
    }

    public void searchForSettings(String searchText) {
        getWait5().until(ExpectedConditions.visibilityOf(searchSettingsField));
        searchSettingsField.sendKeys(searchText);
    }

    public ManageJenkinsPage dismissWarningAlert() {
        getWait5().until(ExpectedConditions.visibilityOf(dismissWarningsAlertButton));
        dismissWarningsAlertButton.click();
        return new ManageJenkinsPage(getDriver());
    }

    public SecurityPage clickViewButton() {
        getWait5().until(ExpectedConditions.visibilityOf(viewButton));
        viewButton.click();
        return new SecurityPage(getDriver());
    }

    public PluginsPage clickPluginManagerButton() {
        getWait5().until(ExpectedConditions.visibilityOf(pluginManagerButton));
        pluginManagerButton.click();
        return new PluginsPage(getDriver());
    }
}