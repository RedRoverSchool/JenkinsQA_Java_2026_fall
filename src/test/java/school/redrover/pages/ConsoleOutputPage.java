package school.redrover.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

public class ConsoleOutputPage extends BasePage {
    @FindBy(css = ".jenkins-copy-button__icon")
    private WebElement consoleCopyButton;
    @FindBy(xpath = "//pre[@id='out']")
    private WebElement consoleOutput;

    public ConsoleOutputPage(WebDriver driver) {
        super(driver);
    }

    public ConsoleOutputPage waitForPageToLoad() {
        getWait2().until(ExpectedConditions.visibilityOf(consoleCopyButton));
                return this;
    }

    public String getConsoleOutputText() {
        return consoleOutput.getText();
    }
}
