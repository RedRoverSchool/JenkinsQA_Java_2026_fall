

package school.redrover;

import org.testng.Assert;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.common.JenkinsUtils;
import school.redrover.common.ProjectUtils;
import school.redrover.pages.HomePage;

public class ProfileThemeTest extends BaseTest {

    private void changeTheme() {
        new HomePage(getDriver())
                .clickAppearanceButton()
                .clickDarkOnAppearance()
                .clickSaveOnAppearance();
    }

    @Test
    public void testChangeThemeFromHomePage() {
        HomePage homePage = new HomePage(getDriver())
                .clickThemeButton()
                .clickDarkThemeOnHomePage();

        Assert.assertTrue(homePage.isDarkThemeEnabled());
    }

    @Test
    public void testChangeThemeFromAppearance() {
        changeTheme();
        HomePage homePage = new HomePage(getDriver());

        Assert.assertTrue(homePage.isDarkThemeEnabled());
    }

    @Test
    public void testCheckingThemeAfterLogOut() {
        HomePage homePage = new HomePage(getDriver());
        changeTheme();
        JenkinsUtils.logout(getDriver());
        getDriver().get(ProjectUtils.getUrl() + "login");
        JenkinsUtils.login(getDriver());

        Assert.assertTrue(homePage.isDarkThemeEnabled());
    }
}