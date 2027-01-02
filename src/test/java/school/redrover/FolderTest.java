package school.redrover;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.FolderConfigurationPage;
import school.redrover.pages.FolderProjectPage;
import school.redrover.pages.HomePage;

import java.util.List;

public class FolderTest extends BaseTest {

    private static final String FOLDER_NAME = "NewFolder";
    private static final String RENAMED_FOLDER_NAME = "RenamedFolder";

    @Test
    public void testCreateFolder() {
        String folderName = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(FOLDER_NAME)
                .selectFolderAndOpenConfiguration()
                .setDisplayName(FOLDER_NAME)
                .clickSaveButton()
                .gotoHomePage()
                .getFirstProjectName();

        Assert.assertEquals(folderName, FOLDER_NAME);
    }

    @Test(dependsOnMethods = "testModifyFolderDisplayNameAndDescription")
    public void testOkButtonDisabledWithEmptyNameField() {

        new HomePage(getDriver())
                .clickNewItem()
                .selectPipeline();

        Assert.assertFalse(getDriver().findElement(By.cssSelector("#ok-button")).isEnabled());
    }

    @Test(dependsOnMethods = "testErrorMessageAfterClearingNameField")
    public void testModifyFolderDisplayNameAndDescription() {
        final String descriptionText = "This is a new description for the folder.";

        String actualDescription = new HomePage(getDriver())
                .openJobsDropDownMenu()
                .clickConfigureInDropDownMenu(new FolderConfigurationPage(getDriver()))
                .setDisplayName(RENAMED_FOLDER_NAME)
                .addDescription(descriptionText)
                .clickSaveButton()
                .getDescription();

        Assert.assertEquals(actualDescription, descriptionText);
    }

    @Test(dependsOnMethods = "testCreateFolder")
    public void testApplyChanges() {
        FolderConfigurationPage configPage = new HomePage(getDriver())
                .openFolder(FOLDER_NAME)
                .openConfigure()
                .openHealthMetricsSection()
                .clickAddMetricButton()
                .selectChildItemWithWorstHealth()
                .clickRecursiveCheckbox()
                .clickApplyButton();

        Assert.assertTrue(configPage.isConfigurationPageOpened(),
                "User should remain on the folder configuration page");
        Assert.assertFalse(configPage.isRecursiveCheckboxSelected(),
                "Recursive checkbox should not be selected");
    }

    @Test(dependsOnMethods = "testApplyChanges")
    public void testAddAnotherHealthMetric() {
        String newHealthMetric = new HomePage(getDriver())
                .openFolder(FOLDER_NAME)
                .openConfigure()
                .openHealthMetricsSection()
                .clickAddMetricButton()
                .selectChildItemWithGivenName()
                .clickApplyButton()
                .openHealthMetricsSection()
                .getTextChildItemWithGivenName();

        Assert.assertTrue(newHealthMetric.contains("Child item with the given name"), newHealthMetric);
    }

    @Test(dependsOnMethods = "testAddAnotherHealthMetric")
    public void testGetHealthMetricsOrder() {
        List<String> originalListOfHealthMetrics = new HomePage(getDriver())
                .openFolder(FOLDER_NAME)
                .openConfigure()
                .openHealthMetricsSection()
                .getHealthMetricsNames();

        Assert.assertTrue(originalListOfHealthMetrics.get(0).contains("Child item with the given name"));
        Assert.assertTrue(originalListOfHealthMetrics.get(1).contains("Child item with worst health"));
    }

    @Test(dependsOnMethods = "testGetHealthMetricsOrder")
    public void testReorderHealthMetricsTest() {
        List<String> reorderedListOfHealthMetrics = new HomePage(getDriver())
                .openFolder(FOLDER_NAME)
                .openConfigure()
                .openHealthMetricsSection()
                .reorderHealthMetrics()
                .getHealthMetricsNames();

        Assert.assertTrue(reorderedListOfHealthMetrics.get(0).contains("Child item with worst health"));
        Assert.assertTrue(reorderedListOfHealthMetrics.get(1).contains("Child item with the given name"));
    }

    @Test(dependsOnMethods = "testCreateFolderWithoutOptionalFields")
    public void testCreateNestedFolder() {
        final String childFolder = "childFolder";
        boolean isChildFolderDisplayed = new HomePage(getDriver())
                .clickNewItem()
                .inputFolderName(FOLDER_NAME)
                .selectFolderAndOpenConfiguration()
                .clickSaveButton()
                .clickNewItemFolder()
                .inputFolderName(childFolder)
                .selectFolderAndOpenConfiguration()
                .clickSaveButton()
                .goToParentFolder(FOLDER_NAME)
                .isItemDisplayed(childFolder);

        Assert.assertTrue(isChildFolderDisplayed, "childFolder should be listed inside " + FOLDER_NAME);
    }

    @Test(dependsOnMethods = "testCreateNestedFolder")
    public void testErrorMessageAfterClearingNameField() {
        String errorMessage = new HomePage(getDriver())
                .clickNewItem()
                .inputFolderName("abc")
                .clearItemName()
                .selectFolder()
                .getErrorMessageText();

        Assert.assertEquals(errorMessage, "This field cannot be empty, please enter a valid name");
    }

    @Test(dependsOnMethods = "testAddDescriptionToFolder")
    public void testCreateFolderWithoutOptionalFields() {
        String folderHeading = new HomePage(getDriver())
                .clickNewItem()
                .inputFolderName("PlainFolder")
                .selectFolderAndOpenConfiguration()
                .clickSaveButton()
                .getMainHeading();

        Assert.assertEquals(folderHeading, "PlainFolder");
    }

    @Test(dependsOnMethods = "testRenameFolder")
    public void testAddDescriptionToFolder() {
        final String folderName = "MyFolder";
        final String description = "My folder description";

        String actualDescription = new HomePage(getDriver())
                .clickNewItem()
                .inputFolderName(folderName)
                .selectFolderAndClickOk()
                .addDescription(description)
                .clickSaveButton()
                .getDescription();

        Assert.assertEquals(actualDescription, description);
    }

    @Test(dependsOnMethods = {"testReorderHealthMetricsTest"})
    public void testRenameFolder() {
        getDriver().findElement(By.id("root-action-SearchAction")).click();
        getDriver().findElement(By.id("command-bar")).sendKeys(FOLDER_NAME);
        getWait5().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href, '/job/" + FOLDER_NAME + "/')]"))).click();

        String actualFolderName = new FolderProjectPage(getDriver())
                .clickRenameInSidePanel()
                .renameWithCorrectName(RENAMED_FOLDER_NAME)
                .goToHomePage()
                .getFirstProjectName();

        Assert.assertEquals(actualFolderName, RENAMED_FOLDER_NAME);
    }
}
