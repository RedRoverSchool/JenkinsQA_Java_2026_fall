package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BaseConfigurationPage;
import school.redrover.pages.common.BasePage;
import school.redrover.pages.components.MenuJenkinsUserComponent;

import java.util.List;

public class HomePage extends BasePage {

    @FindBy(className = "jenkins_ver")
    private WebElement jenkinsVersion;
    @FindBy(id = "description-content")
    private WebElement dashboardDescriptionText;
    @FindBy(id = "description-link")
    private WebElement dashboardDescriptionButton;
    @FindBy(css = "a[href='newJob']")
    private WebElement createJobButton;
    @FindBy(xpath = "//a[.//span[text()='New Item']]")
    private WebElement newItemButton;
    @FindBy(css = ".jenkins-table__link > span:first-child")
    private WebElement firstProjectInJobTable;
    @FindBy(css = ".jenkins-table__link > span")
    private List<WebElement> projectInJobTable;
    @FindBy(className = "jenkins-avatar")
    private WebElement userAvatar;
    @FindBy(css = "a[href='/logout']")
    private WebElement logoutButton;
    @FindBy(id = "j_username")
    private WebElement usernameField;
    @FindBy(xpath = "//button[@class='jenkins-menu-dropdown-chevron']")
    private WebElement jobDropDownMenu;
    @FindBy(partialLinkText = "Rename")
    private WebElement renameJobButton;
    @FindBy(xpath = "//a[contains(@href, 'configure')]")
    private WebElement configureJobButton;
    @FindBy(xpath = "//button[contains(normalize-space(.), 'Delete')]")
    private WebElement deleteJobButton;
    @FindBy(xpath = "//dialog[@class='jenkins-dialog']")
    private WebElement dialogWindow;
    @FindBy(xpath = "//button[@data-id='ok']")
    private WebElement okButton;
    @FindBy(xpath = "//a[@href='/view/all/builds']")
    private WebElement buildsHistoryButton;
    @FindBy(css = "a.jenkins-dropdown__item[href*='/appearance']")
    private WebElement appearanceButton;
    @FindBy(xpath = "//h1")
    private WebElement title;
    @FindBy(css = ".tm-account-theme-picker-select")
    private WebElement themePickerButton;
    @FindBy(xpath = "//*[normalize-space(text())='Dark']")
    private WebElement darkThemeButton;
    @FindBy(css = "a[href='/manage']")
    private WebElement manageButton;
    @FindBy(css = "a[href='configureSecurity']")
    private WebElement securityMenuOption;
    @FindBy(css = "a[href^='/user/']")
    private WebElement profileMenuItem;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public NewItemPage clickNewItem() {
        getWait2().until(ExpectedConditions.elementToBeClickable(newItemButton)).click();

        return new NewItemPage(getDriver());
    }

    public String getFirstProjectName() {
        return firstProjectInJobTable.getText();
    }

    public List<String> getProjectList() {
        return projectInJobTable.stream().map(WebElement::getText).toList();
    }

    public LoginPage clickSignOut() {
        Actions actions = new Actions(getDriver());
        actions.moveToElement(userAvatar).perform();

        getWait5().until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        getWait5().until(ExpectedConditions.visibilityOf(usernameField));

        return new LoginPage(getDriver());
    }

    public MenuJenkinsUserComponent clickUserAvatar() {
        return new MenuJenkinsUserComponent(getDriver(), userAvatar);
    }

    public HomePage openJobsDropDownMenu() {
        jobDropDownMenu.click();

        return this;
    }

    public RenamePage clickRenameInDropDownMenu() {
        getWait2().until(ExpectedConditions.elementToBeClickable(renameJobButton)).click();

        return new RenamePage(getDriver());
    }

    public <T extends BaseConfigurationPage> T clickConfigureInDropDownMenu(T configurationPage) {
        getWait2().until(ExpectedConditions.elementToBeClickable(configureJobButton)).click();

        return configurationPage;
    }

    public HomePage deleteJobFromDropDownMenu() {
        getWait2().until(ExpectedConditions.elementToBeClickable(deleteJobButton)).click();
        getWait2().until(ExpectedConditions.visibilityOf(dialogWindow));
        okButton.click();

        return this;
    }

    public HomePage clickSceduleABuild(String projectName) {
        getWait2().until(ExpectedConditions.elementToBeClickable((By.xpath("//a[@title='Schedule a Build for " + projectName + "']")))).click();

        return this;
    }

    public BuildHistoryPage clickBuildsHistory() {
        getWait2().until(ExpectedConditions.elementToBeClickable(buildsHistoryButton)).click();

        return new BuildHistoryPage(getDriver());
    }

    public String getStartedTitle() {
        return getWait5().until(ExpectedConditions.visibilityOf(title)).getText();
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
        getWait10().until(ExpectedConditions.visibilityOf(userAvatar));

        Actions actions = new Actions(getDriver());
        actions.moveToElement(userAvatar).perform();

        getWait2().until(ExpectedConditions.elementToBeClickable(appearanceButton)).click();

        return new AppearancePage(getDriver());
    }

    public HomePage clickThemeButton() {
        new Actions(getDriver()).moveToElement(userAvatar).perform();

        getWait2().until(ExpectedConditions.elementToBeClickable(themePickerButton)).click();
        return this;
    }

    public HomePage clickDarkThemeOnHomePage() {
        getWait2().until(ExpectedConditions.elementToBeClickable(darkThemeButton)).click();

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

    public FolderProjectPage openFolder(String folderName) {
        WebElement folderLink = getDriver().findElement(By.cssSelector("a[href='job/" + folderName + "/']"));
        folderLink.click();
        getWait10().until(ExpectedConditions.stalenessOf(folderLink));
        return new FolderProjectPage(getDriver());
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

    public OrganizationFolderProjectPage openFirstOrganizationFolder() {
        firstProjectInJobTable.click();
        return new OrganizationFolderProjectPage(getDriver());
    }

    public ManageJenkinsPage openManage() {
        manageButton.click();
        getWait5().until(ExpectedConditions.visibilityOf(securityMenuOption));
        return new ManageJenkinsPage(getDriver());
    }

    public boolean isItemDisabled() {
        return getDriver().findElement(By.className("disabledJob")).isDisplayed();
    }

    public UserProfilePage openUserProfile() {
        getWait10().until(ExpectedConditions.visibilityOf(userAvatar));

        new Actions(getDriver()).moveToElement(userAvatar).perform();
        getWait5().until(ExpectedConditions.elementToBeClickable(profileMenuItem)).click();

        return new UserProfilePage(getDriver());
    }
}
