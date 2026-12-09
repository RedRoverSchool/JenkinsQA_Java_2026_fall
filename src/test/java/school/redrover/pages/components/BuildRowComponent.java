package school.redrover.pages.components;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import school.redrover.pages.common.BaseComponent;

import java.util.List;

public class BuildRowComponent extends BaseComponent {

    @FindBy(css = "a.jenkins-table__link > span")
    private WebElement jobName;
    @FindBy(css = "a.jenkins-badge.model-link")
    private WebElement buildNumber;
    @FindBy(css = "td[data*='T']")
    private WebElement buildTime;
    @FindBy(css = "a[href*='/job/'][href$='/console']")
    private WebElement consoleOutputLink;
    @FindBy(css = "svg[aria-label='success'], svg[aria-label='failure']")
    private WebElement statusIcon;
    @FindBy(css = "svg[aria-label='success'], svg[aria-label='failure']")
    private List<WebElement> completedBuildIcons;
    @FindBy(xpath = "./td[normalize-space(.)='stable' "
            + "or normalize-space(.)='broken since this build']")
    private WebElement status;
    @FindBy(css = "a[href$='/console']")
    private WebElement consoleOutput;

    private final WebElement row;

    public BuildRowComponent(WebDriver driver,  WebElement table) {
        super(driver);
        this.row = table;
        PageFactory.initElements(row, this);
    }

    public String getJobName() {
        return jobName.getText();
    }

    public String getStatusIcon() {
        return statusIcon.getDomAttribute("aria-label");
    }

    public String getBuildNumber() {
        return buildNumber.getText();
    }

    public String getBuildTime() {
        return buildTime.getText();
    }

    public String getStatus() {
        return status.getText();
    }

    public boolean isConsoleOutputDisplayed() {
        return consoleOutput.isDisplayed();
    }

    public boolean isCompleted() {
        return !completedBuildIcons.isEmpty();
    }
}
