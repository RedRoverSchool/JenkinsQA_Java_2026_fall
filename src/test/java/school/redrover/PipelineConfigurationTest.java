package school.redrover;
import org.testng.Assert;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;
import school.redrover.pages.PipelineConfigurationPage;
import school.redrover.pages.StatusPage;

public class PipelineConfigurationTest extends BaseTest {

    @Test
    public void testDisableProject(){
        StatusPage statusPage =  new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName("my test pipeline")
                .selectPipelineAndClickOk()
                .clickDisableButton()
                .clickSaveButton();

        Assert.assertTrue(statusPage.isEnableButtonDisplayed(), "Enable button is not displayed");
        Assert.assertTrue(statusPage.getDisabledMessageText().contains("This project is currently disabled"),
                "Message is absent");
    }

    @Test
    public void testDisabledStateOnDashboard(){
        HomePage homePage =  new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName("my test pipeline")
                .selectPipelineAndClickOk()
                .clickDisableButton()
                .clickSaveButton()
                .goToHomePage();

        Assert.assertTrue(homePage.isItemDisabled(), "Disabled icon is not displayed");
    }

    @Test
    public void testEnableProjectByButton(){
        StatusPage statusPage =  new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName("my test pipeline")
                .selectPipelineAndClickOk()
                .clickDisableButton()
                .clickSaveButton()
                .clickEnableButton();

        Assert.assertTrue(statusPage.isTaskBuildNowDisplayed(), "Ссылка 'Build Now' не отображается на странице!");
    }

    @Test
    public void testEnableProjectByToggle(){
        StatusPage statusPage =  new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName("my test pipeline")
                .selectPipelineAndClickOk()
                .clickDisableButton()
                .clickSaveButton()
                .goToHomePage()
                .openJobsDropDownMenu()
                .clickConfigureInDropDownMenu(new PipelineConfigurationPage(getDriver()))
                .clickDisableButton()
                .clickSaveButton();

        Assert.assertTrue(statusPage.isTaskBuildNowDisplayed(),"Ссылка 'Build Now' не отображается на странице!");
    }
}
