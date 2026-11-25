package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AgentPage extends BasePage {

    public AgentPage(WebDriver driver) {super(driver);}

    public String getAgentTitle() {
        return getDriver().findElement(By.xpath("//h1")).getText();
    }
}
