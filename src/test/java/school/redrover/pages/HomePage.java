package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    @FindBy(className = "jenkins_ver")
    private WebElement jenkinsVersion;

    @FindBy(id = "description-content")
    private WebElement dashboardDescriptionText;

    @FindBy(id = "description-link")
    private WebElement dashboardDescriptionButton;

    @FindBy(css = "a[href='newJob']")
    private WebElement createJobButton;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public NewItemPage clickNewItem() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[.//span[text()='New Item']]"))).click();

        return new NewItemPage(getDriver());
    }

    public String getFirstProjectName() {
        return getDriver().findElement(By.cssSelector(".jenkins-table__link > span:first-child")).getText();
    }

    public LoginPage clickSignOut() {
        WebElement userMenuButton = getDriver().findElement(By.id("root-action-UserAction"));
        Actions actions = new Actions(getDriver());
        actions.moveToElement(userMenuButton).perform();

        getWait5().until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/logout']"))).click();
        getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.id("j_username")));

        return new LoginPage(getDriver());
    }

    public HomePage openJobsDropDownMenu() {
        getDriver().findElement(By.xpath("//button[@class='jenkins-menu-dropdown-chevron']")).click();

        return this;
    }

    public RenamePage clickRenameInDropDownMenu() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Rename"))).click();

        return new RenamePage(getDriver());
    }

    public PipelineConfigurationPage clickConfigureInDropDownMenu() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href, 'configure')]"))).click();

        return new PipelineConfigurationPage(getDriver());
    }

    public HomePage deleteJobFromDropDownMenu() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(normalize-space(.), 'Delete')]"))).click();
        getWait2().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//dialog[@class='jenkins-dialog']")));
        getDriver().findElement(By.xpath("//button[@data-id='ok']")).click();

        return this;
    }

    public HomePage clickSceduleABuild(String projectName) {
        getWait2().until(ExpectedConditions.elementToBeClickable((By.xpath("//a[@title='Schedule a Build for " + projectName + "']")))).click();

        return this;
    }

    public BuildHistoryPage clickBuildsHistory() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/view/all/builds']"))).click();

        return new BuildHistoryPage(getDriver());
    }

    public String getTitle() {
        return getDriver().findElement(By.xpath("//h1")).getText();
    }

    public String getJenkinsVersion() {
        return jenkinsVersion.getText();
    }

    public String getDashboardDescriptionText() {
        return dashboardDescriptionText.getText();
    }

    public String getDashboardDescriptionButtonText() {
        return dashboardDescriptionButton.getText();
    }

    public DescriptionDialog openDescriptionDialog() {
        dashboardDescriptionButton.click();
        return new DescriptionDialog(getDriver()).waitUntilOpened();
    }

    public AppearancePage clickAppearanceButton() {
        WebElement userButton = getWait10().until(ExpectedConditions.visibilityOfElementLocated(By.id("root-action-UserAction")));

        Actions actions = new Actions(getDriver());
        actions.moveToElement(userButton).perform();

        getWait2().until(ExpectedConditions.elementToBeClickable(By.cssSelector("a.jenkins-dropdown__item[href*='/appearance']"))).click();

        return new AppearancePage(getDriver());
    }

    public HomePage clickThemeButton() {
        WebElement userIcon = getDriver().findElement(By.className("jenkins-avatar"));
        new Actions(getDriver()).moveToElement(userIcon).perform();

        getWait2().until(ExpectedConditions.elementToBeClickable(By.cssSelector(".tm-account-theme-picker-select"))).click();
        return this;
    }

    public HomePage clickDarkThemeOnHomePage() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space(text())='Dark']"))).click();

        return this;
    }

    public boolean isDarkThemeEnabled() {
        return !getDriver().findElements(By.cssSelector("html[data-theme='dark']")).isEmpty();
    }

    public StatusPage goToProject(String projectName) {
        WebElement projectLink = getWait5().until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='" + projectName + "']")
        ));

        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].click();", projectLink);

        return new StatusPage(getDriver());
    }
    public ManageJenkinsPage openManageJenkinsAction() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/manage']"))).click();
        return new ManageJenkinsPage(getDriver());
    }

    public FolderPage openFolder(String folderName) {
        WebElement folderLink = getDriver().findElement(By.cssSelector("a[href='job/" + folderName + "/']"));
        folderLink.click();
        getWait10().until(ExpectedConditions.stalenessOf(folderLink));
        return new FolderPage(getDriver());
    }

    public String getCopiedProjectName() {
        return getWait10().until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//table[@id='projectstatus']//a[normalize-space()='Copied']")
        )).getText();
    }

    public NewItemPage clickCreateJobButton() {
        createJobButton.click();
        return new NewItemPage(getDriver());
    }

    public OrganizationFolderPage openFirstOrganizationFolder() {
        getDriver().findElement(By.cssSelector(".jenkins-table__link > span:first-child")).click();
        return new OrganizationFolderPage(getDriver());
    }

    public ManageJenkinsPage openManage() {
        getDriver().findElement(By.cssSelector("a[href='/manage']")).click();
        return new ManageJenkinsPage(getDriver());
    }
}
