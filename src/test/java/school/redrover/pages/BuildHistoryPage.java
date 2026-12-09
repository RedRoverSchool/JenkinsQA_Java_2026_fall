package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;
import school.redrover.pages.components.BuildRowComponent;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class BuildHistoryPage extends BasePage {

    @FindBy(css = "a.jenkins-button[href$='/console']")
    private WebElement consoleLink;
    @FindBy(id = "out")
    private WebElement consoleOutput;
    @FindBy(css = "#main-panel > div > div.jenkins-app-bar__controls > a:nth-child(4)")
    private WebElement consoleTextLink;
    @FindBy(css = "#main-panel > div > div.jenkins-app-bar__controls > a:nth-child(1)")
    private WebElement downloadConsoleLink;
    @FindBy(css = "#main-panel > div > div.jenkins-app-bar__controls > span > button")
    private WebElement copyConsoleButton;
    @FindBy(className = "jenkins-dropdown")
    private WebElement dropDownOfBuild;
    @FindBy(css = "a.jenkins-dropdown__item[href*='confirmDelete']")
    private WebElement deleteBuild;
    @FindBy(css = "tr:has(a.jenkins-table__link > span)")
    private List<WebElement> buildRows;

    public BuildHistoryPage(WebDriver driver) {
        super(driver);
    }

    public BuildHistoryPage clickBuildName(String projectName) {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@data-href, 'job/" + projectName + "/') and contains(@data-href, '/1/')]"))).click();

        getWait10().until(ExpectedConditions.elementToBeClickable(deleteBuild));
        return this;
    }

    public DeleteBuildPage deleteBuild() {

        WebElement deleteItem = getWait10().until(ExpectedConditions.elementToBeClickable(deleteBuild));

        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", deleteItem);
        return new DeleteBuildPage(getDriver());
    }

    public boolean buildsIsEmpty(String projectName) {
        List<WebElement> builds = getDriver().findElements(By.xpath("//a[contains(@href, 'job/" + projectName + "/')]"));

        return builds.isEmpty();
    }

    public BuildHistoryPage waitForBuildsToComplete() {
        getWait10()
                .pollingEvery(Duration.ofSeconds(2))
                .until(driver -> {
                    driver.navigate().refresh();

                    return !buildRows.isEmpty()
                            && buildRows.stream()
                            .map(row -> new BuildRowComponent(driver, row))
                            .allMatch(BuildRowComponent::isCompleted);
                });

        return this;
    }

    public BuildRowComponent getBuildByName(String projectName) {
        return buildRows.stream()
                .map(row -> new BuildRowComponent(getDriver(), row))
                .filter(build -> build.getJobName().equals(projectName))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(
                        "Build not found: " + projectName
                ));
    }

    public List<String> getBuildNames() {
        return buildRows.stream()
                .map(row -> new BuildRowComponent(getDriver(), row))
                .map(BuildRowComponent::getJobName)
                .toList();
    }

    public void clickSortHeader(String columnName) {
        getWait10().until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//th[.//a[normalize-space(text())='"
                                + columnName + "']]//a")
                )
        ).click();
    }

    public String getSortArrow(String columnName) {
        return getWait10().until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//th[.//a[normalize-space(text())='"
                                + columnName + "']]//span[@class='sortarrow']")
                )
        ).getText().trim();
    }

    public BuildHistoryPage openConsole() {
        getWait10().until(ExpectedConditions.visibilityOf(consoleLink)).click();

        return this;
    }

    public boolean isConsoleOutputIsDisplayed() {
        return getWait2().until(ExpectedConditions.visibilityOf(consoleOutput)).isDisplayed();
    }

    public String getConsoleOutput() {
        return getWait5().until(ExpectedConditions.visibilityOf(consoleOutput)).getText();
    }

    public BuildHistoryPage clickConsoleTextLink() {
        getWait5().until(ExpectedConditions.elementToBeClickable(consoleTextLink)).click();
        getWait2().until(ExpectedConditions.urlContains("consoleText"));

        return this;
    }

    public String getDownloadHistoryLink() {
        return getWait5().until(ExpectedConditions.elementToBeClickable(downloadConsoleLink)).getAttribute("href");

    }

    public BuildHistoryPage clickCopyButton() {
        getWait5().until(
                ExpectedConditions.elementToBeClickable(copyConsoleButton)).click();
        return this;
    }

    public boolean isCopyButtonCopied() {
        return getWait5().until(driver -> copyConsoleButton
                        .getAttribute("class")
                        .contains("jenkins-copy-button--copied"));
    }
}
