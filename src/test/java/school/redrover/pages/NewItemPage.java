package school.redrover.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

public class NewItemPage extends BasePage {

    private static final By ERROR_MESSAGE_TEXT = By.xpath("//div[@class='error']");

    @FindBy(id = "name")
    private WebElement nameField;

    @FindBy(xpath = "//label//span[text()='Pipeline']")
    private WebElement pipelineItem;

    @FindBy(id = "ok-button")
    private WebElement okButton;

    @FindBy(className = "hudson_model_FreeStyleProject")
    private WebElement freeStyleItem;

    @FindBy(xpath = "//label//span[text()='Multibranch Pipeline']")
    private WebElement multibranchPipelineItem;

    @FindBy(className = "com_cloudbees_hudson_plugins_folder_Folder")
    private WebElement folderItem;

    @FindBy(className = "jenkins_branch_OrganizationFolder")
    private WebElement organizationFolderItem;

    @FindBy(xpath = "//*[@id='duplicate-job']/div[2]")
    private WebElement duplicateExistingItem;

    @FindBy(id = "from")
    private  WebElement copyNewItemFromField;

    @FindBy(id = "side-panel")
    private WebElement sidePanel;

    @FindBy(xpath = "//label[input[@value='hudson.matrix.MatrixProject']]")
    private WebElement multiConfigurationProject;

    public NewItemPage(WebDriver driver) {
        super(driver);
    }

    public NewItemPage inputProjectName(String projectName) {
        getWait10().until(ExpectedConditions.elementToBeClickable(nameField));
        nameField.clear();
        nameField.sendKeys(projectName);

        return this;
    }

    public NewItemPage selectPipeline() {
        pipelineItem.click();

        return this;
    }

    public PipelineConfigurationPage selectPipelineAndClickOk() {
        pipelineItem.click();
        getWait2().until(ExpectedConditions.elementToBeClickable(okButton)).click();

        // waiting for the new page
        getWait10().until(ExpectedConditions.visibilityOf(sidePanel));

        return new PipelineConfigurationPage(getDriver());
    }

    public FreestyleConfigurationPage selectFreestyleAndClickOK() {
        freeStyleItem.click();
        getWait5().until(ExpectedConditions.elementToBeClickable(okButton)).click();
        getWait10().until(ExpectedConditions.visibilityOfElementLocated(By.name("description")));

        return new FreestyleConfigurationPage(getDriver());
    }

    public MultibranchPipelineConfigurationPage selectMultibranchePipelineAndClickOk() {
        multibranchPipelineItem.click();
        okButton.click();

        // waiting for the new page
        getWait10().until(ExpectedConditions.visibilityOfElementLocated(By.id("side-panel")));

        return new MultibranchPipelineConfigurationPage(getDriver());
    }

    public OrganizationFolderConfigurationPage selectOrganizationFolderAndClickOk() {
        WebDriver driver = getDriver();
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0, 1000)", "");
        organizationFolderItem.click();
        getWait2().until(ExpectedConditions.elementToBeClickable(okButton)).click();

        // waiting for the new page
        getWait10().until(ExpectedConditions.visibilityOf(sidePanel));

        return new OrganizationFolderConfigurationPage(getDriver());
    }

    public FolderConfigurationPage selectFolderAndOpenConfiguration() {
        folderItem.click();
        getWait2().until(ExpectedConditions.elementToBeClickable(okButton)).click();

        getWait5().until(ExpectedConditions.urlContains("/configure"));

        return new FolderConfigurationPage(getDriver());
    }

    public String getErrorMessageText() {
        return getWait2().until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(ERROR_MESSAGE_TEXT))).getText();
    }

    public NewItemPage inputFolderName(String folderName) {
        nameField.sendKeys(folderName);
        return this;
    }

    public NewItemPage clearItemName() {
        nameField.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        return this;
    }

    public NewItemPage selectFolder() {
        folderItem.click();
        return this;
    }

    public CopiedProjectConfigurationPage selectCopyFromAndInputNameAndClickOK(String projectName){
        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", duplicateExistingItem);

        getWait2().until(ExpectedConditions.elementToBeClickable(duplicateExistingItem)).click();
        copyNewItemFromField.sendKeys(projectName);
        okButton.click();

        return new CopiedProjectConfigurationPage(getDriver());
    }
  
    public FolderConfigurationPage selectFolderAndClickOk() {
      
        WebElement folder = getDriver().findElement(By.className("com_cloudbees_hudson_plugins_folder_Folder"));
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", folder);
        folder.click();
        getWait5().until(ExpectedConditions.elementToBeClickable(By.id("ok-button"))).click();
        getWait5().until(ExpectedConditions.urlContains("/configure"));

        return new FolderConfigurationPage(getDriver());
    }

    public NewItemPage enterNameAndSelectProjectType() {
        nameField.sendKeys("TestJava");
        getDriver().findElement(By.cssSelector(".jenkins-choice-list__item__icon")).click();
        return this;
    }

    public boolean isOkButtonEnabled() {
        return okButton.isEnabled();
    }

    public MultiConfigurationPage selectMultiConfigurationProjectAndClickOk() {
        multiConfigurationProject.click();
        okButton.click();

        // waiting for the new page
        getWait10().until(ExpectedConditions.visibilityOfElementLocated(By.id("side-panel")));

        return new MultiConfigurationPage(getDriver());
    }
}
