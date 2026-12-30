package school.redrover;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.BuildHistoryPage;
import school.redrover.pages.HomePage;
import school.redrover.pages.components.BuildRowComponent;

import java.util.List;

public class BuildHistoryTest extends BaseTest {

    private static final String PROJECT_NAME = "BuildHistoryTest";
    private static final String SUCCESS_PIPELINE = "Success";
    private static final String FAIL_PIPELINE = "Fail";

    @Test
    public void testBuildHistoryConsoleOutput() {
        BuildHistoryPage consoleOutput = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(PROJECT_NAME)
                .selectFreestyleAndClickOK()
                .clickSaveButton()
                .clickBuildNow()
                .waitForBuildHistory()
                .goToHomePage()
                .clickBuildsHistory()
                .openConsole();

        Assert.assertTrue(consoleOutput.isConsoleOutputIsDisplayed(), "Консольный вывод билда не отображается");
    }

    @Test(dependsOnMethods = "testBuildHistoryConsoleOutput")
    public void testConteinsConsoleOutput() {
        String consoleOutput = new HomePage(getDriver())
                .clickBuildsHistory()
                .openConsole()
                .getConsoleOutput();

        Assert.assertTrue(consoleOutput.contains("Started by user"),
                "В консоли нет 'Started by user'");
        Assert.assertTrue(consoleOutput.contains("Building in workspace"),
                "В консоли нет 'Building in workspace'");
        Assert.assertTrue(consoleOutput.contains("Finished"),
                "В консоли нет 'Finished'");
    }

    @Test(dependsOnMethods = "testConteinsConsoleOutput")
    public void testTextConsoleOutput() {
        new HomePage(getDriver())
                .clickBuildsHistory()
                .openConsole()
                .clickConsoleTextLink();

        Assert.assertTrue(getDriver().getCurrentUrl().endsWith("consoleText"), "Текстовая страница не обнаружена");
    }

    @Test(dependsOnMethods = "testTextConsoleOutput")
    public void testDownloadHistory() {
        String downButton = new HomePage(getDriver())
                .clickBuildsHistory()
                .openConsole()
                .getDownloadHistoryLink();

        Assert.assertTrue(downButton.endsWith("/consoleText"), "Ссылка не ведет на файл лога" + downButton);
    }

    @Test(dependsOnMethods = "testTextConsoleOutput")
    public void testCopyHistory() {
        boolean copyButton = new HomePage(getDriver())
                .clickBuildsHistory()
                .openConsole()
                .clickCopyButton()
                .isCopyButtonCopied();

        Assert.assertTrue(copyButton, "Кнопка COPY не стала зеленой, значит текст не скопировался");
    }

    public void createFreestyle() {
        new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(PROJECT_NAME)
                .selectFreestyleAndClickOK()
                .clickSaveButton()
                .gotoHomePage()
                .getFirstProjectName();
    }
    @Ignore
    @Test
    public void testDeleteBuild(){
        createFreestyle();
        BuildHistoryPage deleteBuild = new HomePage(getDriver())
                .clickSceduleABuild(PROJECT_NAME)
                .clickBuildsHistory()
                .clickBuildName(PROJECT_NAME)
                .deleteBuild()
                .clickSubmitButton()
                .gotoHomePage()
                .clickBuildsHistory();

        Assert.assertTrue(deleteBuild.buildsIsEmpty(PROJECT_NAME));
    }

    @Test
    public void testBuildHistoryInformation() {

        BuildRowComponent firstBuild = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(SUCCESS_PIPELINE)
                .selectPipelineAndClickOk()
                .clickSaveButton()
                .clickBuildNow()
                .gotoHomePage()
                .clickBuildsHistory()
                .waitForBuildsToComplete()
                .getBuildByName(SUCCESS_PIPELINE);

        Assert.assertEquals(firstBuild.getJobName(), SUCCESS_PIPELINE);
        Assert.assertEquals(firstBuild.getBuildNumber(), "#1");
        Assert.assertEquals(firstBuild.getStatusIcon(), "success");
        Assert.assertFalse(firstBuild.getBuildTime().isBlank());
        Assert.assertEquals(firstBuild.getStatus(), "stable");
        Assert.assertTrue(firstBuild.isConsoleOutputDisplayed());

        BuildHistoryPage buildHistoryPage = new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(FAIL_PIPELINE)
                .selectPipelineAndClickOk()
                .gotoHomePage()
                .clickSceduleABuild(FAIL_PIPELINE)
                .clickBuildsHistory()
                .waitForBuildsToComplete();

        BuildRowComponent secondBuild = buildHistoryPage
                .getBuildByName(FAIL_PIPELINE);

        Assert.assertEquals(secondBuild.getJobName(), FAIL_PIPELINE);
        Assert.assertEquals(secondBuild.getBuildNumber(), "#1");
        Assert.assertEquals(secondBuild.getStatusIcon(), "failure");
        Assert.assertFalse(secondBuild.getBuildTime().isBlank());
        Assert.assertEquals(secondBuild.getStatus(), "broken since this build");
        Assert.assertTrue(secondBuild.isConsoleOutputDisplayed());

        Assert.assertEquals(
                buildHistoryPage.getBuildNames(),
                List.of(FAIL_PIPELINE, SUCCESS_PIPELINE)
        );
    }

    @Ignore
    @Test(dependsOnMethods = "testBuildHistoryInformation")
    public void testSortBuildHistory() {

        BuildHistoryPage buildHistoryPage = new HomePage(getDriver())
                .clickBuildsHistory();

        assertSorting(buildHistoryPage, "Time Since", "↓",
                SUCCESS_PIPELINE, FAIL_PIPELINE);
        assertSorting(buildHistoryPage, "Time Since", "↑",
                FAIL_PIPELINE, SUCCESS_PIPELINE);

        assertSorting(buildHistoryPage, "S", "↑",
                SUCCESS_PIPELINE, FAIL_PIPELINE);
        assertSorting(buildHistoryPage, "S", "↓",
                FAIL_PIPELINE, SUCCESS_PIPELINE);

        assertSorting(buildHistoryPage, "Build", "↑",
                SUCCESS_PIPELINE, FAIL_PIPELINE);
        assertSorting(buildHistoryPage, "Build", "↓",
                FAIL_PIPELINE, SUCCESS_PIPELINE);

        assertSorting(buildHistoryPage, "Status", "↑",
                SUCCESS_PIPELINE, FAIL_PIPELINE);
        assertSorting(buildHistoryPage, "Status", "↓",
                FAIL_PIPELINE, SUCCESS_PIPELINE);
    }

    private void assertSorting(
            BuildHistoryPage page,
            String columnName,
            String expectedArrow,
            String firstBuild,
            String secondBuild
    ) {
        page.clickSortHeader(columnName);

        Assert.assertEquals(page.getSortArrow(columnName), expectedArrow);
        Assert.assertEquals(page.getBuildNames(), List.of(firstBuild, secondBuild));
    }
}
