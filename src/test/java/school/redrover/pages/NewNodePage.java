package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewNodePage extends BasePage{

    public NewNodePage(WebDriver driver) {super(driver);}

    public NodesPage createPermanentAgent(String name) {
        getDriver().findElement(By.xpath("//input[@id='name']")).sendKeys(name);
        getDriver().findElement(By.xpath("//label[@class='jenkins-radio__label' and text()='Permanent Agent']")).click();
        getDriver().findElement(By.xpath("//button[@value='Create']")).click();
        getDriver().findElement(By.xpath("//button[@value='Save']")).click();
        return new NodesPage(getDriver());
    }
}
