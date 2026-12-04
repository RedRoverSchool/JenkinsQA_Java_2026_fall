package school.redrover;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.BuildHistoryPage;
import school.redrover.pages.HomePage;

public class BuildHistoryTest extends BaseTest {

    private static final String PROJECT_NAME = "BuildHistoryTest";

    @Ignore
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

    @Ignore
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

    @Ignore
    @Test(dependsOnMethods = "testConteinsConsoleOutput")
    public void testTextConsoleOutput() {
        new HomePage(getDriver())
                .clickBuildsHistory()
                .openConsole()
                .clickConsoleTextLink();

        Assert.assertTrue(getDriver().getCurrentUrl().endsWith("consoleText"), "Текстовая страница не обнаружена");
    }

    @Ignore
    @Test(dependsOnMethods = "testTextConsoleOutput")
    public void testDownloadHistory() {
        String downButton = new HomePage(getDriver())
                .clickBuildsHistory()
                .openConsole()
                .getDownloadHistoryLink();

        Assert.assertTrue(downButton.endsWith("/consoleText"), "Ссылка не ведет на файл лога" + downButton);
    }

    @Ignore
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
}
