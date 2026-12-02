package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class ConfigureNodePage extends BasePage {
    public ConfigureNodePage(WebDriver driver) {super(driver);}

    public ConfigureNodePage setNodeDescription(String nodeDescription) {
        getDriver().findElement(By.xpath("//textarea[@name='nodeDescription']")).sendKeys(nodeDescription);
        return this;
    }
    public ConfigureNodePage setRemoteRootDescription(String remoteRootDirectory) {
        getDriver().findElement(By.xpath("//div[text()='Remote root directory']/following-sibling::*//input[@type='text']")).sendKeys(remoteRootDirectory);
        return this;
    }
    public ConfigureNodePage setLabelString(String labelString) {
        getDriver().findElement(By.xpath("//input[@name='_.labelString']")).sendKeys(labelString);
        return this;
    }
    public ConfigureNodePage setUsage() {
        Select selectMode = new Select(getDriver().findElement(By.name("mode")));
        selectMode.selectByVisibleText("Use this node as much as possible");
        return this;
    }
    public ConfigureNodePage setLaunchMethod() {
        Select selectLaunchMethod = new Select(getDriver().findElement(By.xpath("//div[normalize-space(text())='Launch method']/following-sibling::*/select[@class='jenkins-select__input dropdownList']")));
        selectLaunchMethod.selectByVisibleText("Launch agent by connecting it to the controller");
        return this;
    }
    public AgentPage clickSaveButton() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@value='Save']"))).click();
        return new AgentPage(getDriver());
    }

    public ConfigureNodePage clickDeleteOnLeftSideMenu() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-url='doDelete']"))).click();
        return this;
    }

    public ConfigureNodePage deleteNode() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-id='ok']"))).click();
        return this;
    }

    public NodesPage navigateBackToNodesPageWhenTheRowIsInvisible(String name) {
        getWait2().until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//table[@id='computers']//tr[contains(@id, '" + name + "')]")));
        return new NodesPage(getDriver());
    }
}
