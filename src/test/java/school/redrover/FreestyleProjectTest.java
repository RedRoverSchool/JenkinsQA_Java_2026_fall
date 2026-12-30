package school.redrover;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Ignore;
import school.redrover.common.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.FreestyleConfigurationPage;
import school.redrover.pages.HomePage;
import school.redrover.pages.StatusPage;

public class FreestyleProjectTest extends BaseTest {
    private static final String ITEM_NAME = "test";
    private static final String DESCRIPTION = "test description";
    private static final String PROJECT_NAME = "Freestyle_Description";
    private static final String DESK_TEXT = "This is my test";
    private static final String DESK_ADD_TEXT = "A new text for description";
    private static final String DESK_EDIT_TEXT = "I edited the text";
    private static final String OLD_TEXT = "This is old text";
    private static final String PROJECT_SCM_NAME = "MyFreestyleProjectSCM";

    @Test
    public void testCreate() {
        String projectName = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(ITEM_NAME)
                .selectFreestyleAndClickOK()
                .clickSaveButton()
                .gotoHomePage()
                .getFirstProjectName();

        Assert.assertEquals(projectName, ITEM_NAME);
    }

    @Test(dependsOnMethods = "testCreate")
    public void testCreateBuild() {
        String consoleOutputText = new HomePage(getDriver())
                .goToProject(ITEM_NAME)
                .openFreestyleConfigurationPage()
                .clickSaveButton()
                .clickBuildNow()
                .clickCircleLogoSuccessBuild()
                .getConsoleOutputText();

        Assert.assertTrue(consoleOutputText.contains("Finished: SUCCESS"));
    }

    @Test
    public void testApplyButton() {
        String notificationText = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(ITEM_NAME)
                .selectFreestyleAndClickOK()
                .addDescription(DESCRIPTION)
                .clickApplyButton()
                .getNotificationText();

        Assert.assertEquals(notificationText, "Saved", "Changes were not applied");
    }

    @Test
    public void testIsTriggerSectionAvailable() {
        FreestyleConfigurationPage configPage = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(ITEM_NAME)
                .selectFreestyleAndClickOK();

        Assert.assertTrue(
                configPage.isTriggerSectionDisplayed(), "Секция Triggers не отображается");
        Assert.assertTrue(
                configPage.areTriggerCheckboxesDisplayed("pseudoRemoteTrigger", "hudson-triggers-SCMTrigger"),
                "Один из чекбоксов не отображается");
    }

    @Test
    public void testBuildPeriodicallyPositive() {
        FreestyleConfigurationPage configPage = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(ITEM_NAME)
                .selectFreestyleAndClickOK()
                .checkBuildPeriodically()
                .inputSchedule("H H * * *")
                .clickApplyButton();

        Assert.assertEquals(configPage.getNotificationText(), "Saved");
        Assert.assertTrue(configPage.getScheduleValidationMessage().contains("Would last have run at"));
    }

    @Test
    public void testBuildPeriodicallyWarning() {
        FreestyleConfigurationPage configPage = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(ITEM_NAME)
                .selectFreestyleAndClickOK()
                .checkBuildPeriodically()
                .inputSchedule("0 0 * * *")
                .clickApplyButton();

        Assert.assertEquals(configPage.getNotificationText(), "Saved");
        Assert.assertTrue(configPage.getScheduleValidationMessage().contains("Would last have run at"));
        Assert.assertTrue(configPage.getScheduleWarningMessage().contains("Spread load evenly by using"));
    }

    @Ignore
    @Test(dependsOnMethods = "testCreate")
    public void testAddPostBuildAction() {
        getWait5().until(ExpectedConditions.elementToBeClickable(By.cssSelector("#job_" + ITEM_NAME + " a"))).click();
        getWait5().until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href$='configure']"))).click();

        By addButton = By.xpath("//button[contains(., 'Add post-build action')]");
        WebElement button = getWait5().until(
                ExpectedConditions.visibilityOfElementLocated(addButton)
        );

        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", button
        );
        getWait5().until(ExpectedConditions.elementToBeClickable(addButton)).click();

        Assert.assertTrue(
                getWait5().until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space()='Aggregate downstream test results']")
                )).isDisplayed()
        );
    }

    @Test(dependsOnMethods = "testCreate")
    public void testDisableProject() {

        final String disableText = "This project is currently disabled";
        StatusPage statusPage = new HomePage(getDriver())
                .goToProject(ITEM_NAME)
                .openFreestyleConfigurationPage()
                .clickEnableAndDisableButton()
                .clickSaveButton();
        String actualText = statusPage.getWarningText();

        Assert.assertTrue(actualText.contains(disableText));
    }

    @Test(dependsOnMethods = "testDisableProject")
    public void testEnableProject() {
        StatusPage statusPage = new HomePage(getDriver())
                .goToProject(ITEM_NAME)
                .openFreestyleConfigurationPage()
                .clickEnableAndDisableButton()
                .clickSaveButton();

        Assert.assertTrue(statusPage.isWarningGone());
    }

    @Test(dependsOnMethods = "testCreate")
    public void testNewItemCopyFrom() {
        String projectName = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName("Copied")
                .selectCopyFromAndInputNameAndClickOK(ITEM_NAME)
                .saveCopiedProject()
                .goToHomePage()
                .getCopiedProjectName();
        Assert.assertEquals(projectName, "Copied");
    }

    @Test(dependsOnMethods = "testCreate")
    public void testEnvironmentAvailable() {
        new HomePage(getDriver())
                .openJobsDropDownMenu()
                .clickConfigureInDropDownMenu(new FreestyleConfigurationPage(getDriver()));

        String actualName = new FreestyleConfigurationPage(getDriver())
                .environmentSectionGetText();

        Assert.assertEquals(
                actualName,
                "Environment");
    }

    @Test
    public void testFieldDescription() {
        FreestyleConfigurationPage descriptionField = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(PROJECT_NAME)
                .selectFreestyleAndClickOK();

        Assert.assertTrue(descriptionField.isDescriptionFieldDisplayed(), "Элемент поля не виден");
    }

    @Test
    public void testPreviewDescription() {
        FreestyleConfigurationPage preview = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(PROJECT_NAME)
                .selectFreestyleAndClickOK();

        Assert.assertTrue(preview.isPreviewPointDisplayed(), "Элемент Preview не видна");
    }

    @Test
    public void testSaveAndVerifyOnStatusPageDescription() {
        StatusPage descStatus = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(PROJECT_NAME)
                .selectFreestyleAndClickOK()
                .addDescription(DESK_TEXT)
                .clickSaveButton();

        Assert.assertEquals(descStatus.getDescriptionText(), DESK_TEXT, "Текст на странице не совпал");
    }

    @Test
    public void testAddNewDescription() {
        StatusPage statusPage = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(PROJECT_NAME)
                .selectFreestyleAndClickOK()
                .clickSaveButton()
                .clickEditDescription()
                .inputDescription(DESK_ADD_TEXT)
                .clickSaveDescription();

        Assert.assertEquals(statusPage.getDescriptionText(), DESK_ADD_TEXT, "Текст не совпал");
        Assert.assertTrue(statusPage.getDescriptionLinkText().contains("Edit description"), "Текст ссылки не изменился на 'Edit description'");
    }

    @Test
    public void testUpdateDescription() {
        StatusPage statusPage = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(PROJECT_NAME)
                .selectFreestyleAndClickOK()
                .clickSaveButton()
                .clickEditDescription()
                .inputDescription(OLD_TEXT)
                .clickSaveDescription()
                .waitForDescriptionText(OLD_TEXT)
                .clickEditDescription()
                .clearDescriptionText()
                .inputDescription(DESK_EDIT_TEXT)
                .clickSaveDescription()
                .waitForDescriptionText(DESK_EDIT_TEXT);

        Assert.assertEquals(statusPage.getDescriptionText(), DESK_EDIT_TEXT, "Текст не изменился");
    }

    @Test
    public void testScmSectionIsPresent() {
        FreestyleConfigurationPage page = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(PROJECT_SCM_NAME)
                .selectFreestyleAndClickOK();

        Assert.assertTrue(page.isScmSectionDisplayed(), "Секция Source Code Management не отображается");
    }

    @Test
    public void testUserCanSelectScmType() {
        FreestyleConfigurationPage page = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(PROJECT_SCM_NAME)
                .selectFreestyleAndClickOK()
                .selectScmType("Git");

        Assert.assertTrue(page.isScmTypeSelected("Git"));
    }

}
