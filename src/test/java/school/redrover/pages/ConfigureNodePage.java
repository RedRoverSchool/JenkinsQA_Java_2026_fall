package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import school.redrover.pages.common.BasePage;

public class ConfigureNodePage extends BasePage {

    @FindBy(xpath = "//textarea[@name='nodeDescription']")
    private WebElement nodeDescription;

    @FindBy(xpath = "//div[text()='Remote root directory']/following-sibling::*//input[@type='text']")
    private WebElement remoteRootDirectory;

    @FindBy(xpath = "//input[@name='_.labelString']")
    private WebElement labelString;

    @FindBy(name = "mode")
    private WebElement mode;

    @FindBy(xpath = "//div[normalize-space(text())='Launch method']/following-sibling::*/select[@class='jenkins-select__input dropdownList']")
    private WebElement method;

    @FindBy(xpath = "//button[@value='Save']")
    private WebElement saveButton;

    @FindBy(xpath = "//a[@data-url='doDelete']")
    private WebElement deleteButton;

    @FindBy(xpath = "//button[@data-id='ok']")
    private WebElement okButton;

    public ConfigureNodePage(WebDriver driver) {super(driver);}

    public ConfigureNodePage setNodeDescription(String description) {
        getWait2().until(ExpectedConditions.visibilityOf(nodeDescription)).sendKeys(description);
        return this;
    }

    public ConfigureNodePage setRemoteRootDescription(String remoteRoot) {
        getWait2().until(ExpectedConditions.visibilityOf(remoteRootDirectory)).sendKeys(remoteRoot);
        return this;
    }

    public ConfigureNodePage setLabelString(String label) {
        getWait2().until(ExpectedConditions.visibilityOf(labelString)).sendKeys(label);
        return this;
    }

    public ConfigureNodePage setUsage(String usage) {
        Select selectMode = new Select(getWait2().until(ExpectedConditions.visibilityOf(mode)));
        selectMode.selectByVisibleText(usage);
        return this;
    }

    public ConfigureNodePage setLaunchMethod(String launchMethod) {
        Select selectLaunchMethod = new Select(getWait2().until(ExpectedConditions.visibilityOf(method)));
        selectLaunchMethod.selectByVisibleText(launchMethod);
        return this;
    }

    public AgentPage clickSaveButton() {
        getWait2().until(ExpectedConditions.visibilityOf(saveButton));
        saveButton.click();
        return new AgentPage(getDriver());
    }

    public ConfigureNodePage clickDeleteOnLeftSideMenu() {
        getWait2().until(ExpectedConditions.visibilityOf(deleteButton));
        deleteButton.click();
        return this;
    }

    public ConfigureNodePage deleteNode() {
        getWait2().until(ExpectedConditions.visibilityOf(okButton));
        okButton.click();
        return this;
    }

    public NodesPage navigateBackToNodesPageWhenTheRowIsInvisible(String name) {
        getWait2().until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//table[@id='computers']//tr[contains(@id, '" + name + "')]")));
        return new NodesPage(getDriver());
    }
}
