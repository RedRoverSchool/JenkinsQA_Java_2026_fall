package school.redrover;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;
import school.redrover.pages.OrganizationFolderPage;

public class OrganizationFolderTest extends BaseTest {

    private static final String ORGANIZATION_FOLDER_NAME = "Organization_folder";
    private static final String DESCRIPTION = "TestDescription";
    private static final String DISPLAY_NAME = "TestDisplayName";

    @Test
    public void testCreateOrganizationFolder() {
        String organizationFolderName = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(ORGANIZATION_FOLDER_NAME)
                .selectOrganizationFolderAndClickOk()
                .gotoHomePage()
                .getFirstProjectName();

        Assert.assertEquals(organizationFolderName, ORGANIZATION_FOLDER_NAME);
    }

    @Ignore
    @Test(dependsOnMethods = "testCreateOrganizationFolder")
    public void testEditOrganizationFolder() {
        OrganizationFolderPage organizationFolderPage = new HomePage(getDriver())
                .openFirstOrganizationFolder()
                .openConfigure()
                .addDescription(DESCRIPTION)
                .addDisplayName(DISPLAY_NAME)
                .clickSaveButton();

        Assert.assertEquals(organizationFolderPage.getDisplayNameText(), DISPLAY_NAME);
        Assert.assertEquals(organizationFolderPage.getDescriptionText(), DESCRIPTION);
    }
}
