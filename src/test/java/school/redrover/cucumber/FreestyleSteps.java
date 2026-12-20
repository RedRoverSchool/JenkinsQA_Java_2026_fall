package school.redrover.cucumber;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import school.redrover.common.CucumberDriver;
import school.redrover.pages.*;
import school.redrover.pages.common.BasePage;

public class FreestyleSteps {

    private HomePage homePage;

    private NewItemPage newItemPage;

    private FreestyleConfigurationPage freestyleConfigurationPage;
    private FolderConfigurationPage folderConfigurationPage;

    private StatusPage freestyleProjectPage;

    @When("Go to NewJob")
    public void goToNewJob() {
        newItemPage = new HomePage(CucumberDriver.getDriver())
                .clickNewItem();
    }

    @And("Type job name {string}")
    public void enterItemName(String name) {
        newItemPage.inputProjectName(name);
    }


    @And("Choose job type as {string} and click Ok")
    public void setJobType(String jobType) {
        if ("FreestyleProject".equals(jobType)) {
            freestyleConfigurationPage = newItemPage.selectFreestyleAndClickOK();
        } else if ("Folder".equals(jobType)) {
            folderConfigurationPage = newItemPage.selectFolderAndClickOk();
        } else {
            throw new RuntimeException("Project type {%s} does not found.".formatted(jobType));
        }
    }

    @And("Save config and go to Freestyle job")
    public void saveConfigAndGoToFreestyleJob() {
        freestyleProjectPage = freestyleConfigurationPage.clickSaveButton();
    }

    @Then("Freestyle job name is {string}")
    public void assertFreestyleJobName(String jobName) {
        Assert.assertEquals(freestyleProjectPage.getMainHeading(), jobName);
    }

    @When("Click Freestyle job {string}")
    public void clickFreestyleJob(String jobName) {

    }

    @And("Click Freestyle configure")
    public void clickFreestyleConfigure() {

    }

    @And("Type Freestyle job description as {string}")
    public void setFreestyleJobDescription(String jobDescription) {

    }

    @Then("Job description is {string}")
    public void assertFreestyleJobDescription(String jobDescription) {
        //Assert.assertEquals(?, jobDescription);
    }

    @And("Go to Home page")
    public void goToHomePage() {
        homePage = new BasePage(CucumberDriver.getDriver()).gotoHomePage();
    }

    @And("Job with name {string} is exists")
    public void checkJobName(String jobName) {
        Assert.assertListContainsObject(homePage.getProjectList(), jobName,
                "Project {%s} not found.".formatted(jobName));
    }
}