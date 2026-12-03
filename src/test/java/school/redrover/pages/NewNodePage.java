package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class NewNodePage extends BasePage{

    public NewNodePage(WebDriver driver) {super(driver);}

    public NewNodePage fillInTheNameField(String name) {
        getDriver().findElement(By.xpath("//input[@id='name']")).sendKeys(name);
        return this;
    }

    public NewNodePage clickRadioButton() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@class='jenkins-radio__label' and text()='Permanent Agent']"))).click();
        return this;
    }

    public NewNodePage createPermanentAgent() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@value='Create']"))).click();
        return this;
    }

    public NodesPage savePermanentAgent() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@value='Save']"))).click();
        return new NodesPage(getDriver());
    }
}
