package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrganizationFolderPage extends BasePage{
    public OrganizationFolderPage(WebDriver driver) {
        super(driver);
    }

    public OrganizationFolderConfigurationPage openConfigure() {
        getDriver().findElement(By.xpath("//span[text()='Configure']/ancestor::a")).click();
        return new OrganizationFolderConfigurationPage(getDriver());
    }
}
