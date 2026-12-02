package school.redrover;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;
import school.redrover.pages.FreestyleConfigurationPage;

import java.util.UUID;

public class FreestyleProject1Test extends BaseTest {

    private final String projectName = "test";

    @Test
    public void testCreate() {
        String actualName = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(projectName)
                .selectFreestyleAndClickOK()
                .clickSaveButton()
                .goToHomePage()
                .getFirstProjectName();

        Assert.assertEquals(
                actualName,
                projectName,
                "Имя проекта не совпадает");
    }

    @Test(dependsOnMethods = "testCreate")
    public void testEnvironmentAvailable() {
        new HomePage(getDriver())
                .openJobsDropDownMenu()
                .clickConfigureInDropDownMenu();

        String actualName = new FreestyleConfigurationPage(getDriver())
                .environmentSectionGetText();

        Assert.assertEquals(
                actualName,
                "Environment");
    }



}
