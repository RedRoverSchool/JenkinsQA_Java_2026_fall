package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OrganizationFolderConfigurationPage extends BasePage{

    public OrganizationFolderConfigurationPage(WebDriver driver) {
        super(driver);
    }

    public OrganizationFolderConfigurationPage addDescription(String description) {
        getDriver().findElement(By.tagName("textarea")).clear();
        getDriver().findElement(By.tagName("textarea")).sendKeys(description);
        return this;
    }

    public OrganizationFolderConfigurationPage addDisplayName(String displayName) {
        getDriver().findElement(By.xpath("//div[text()='Display Name']/following-sibling::div/input")).clear();
        getDriver().findElement(By.xpath("//div[text()='Display Name']/following-sibling::div/input")).sendKeys(displayName);
        return this;
    }

    public OrganizationFolderPage clickSaveButton() {
        getDriver().findElement(By.xpath("//button[@name='Submit']")).click();

        getWait10().until(ExpectedConditions.presenceOfElementLocated(By.id("side-panel")));

        return new OrganizationFolderPage(getDriver());
    }
}
