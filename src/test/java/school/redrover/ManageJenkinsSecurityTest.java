package school.redrover;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;
import school.redrover.pages.SecurityPage;
import java.util.List;

public class ManageJenkinsSecurityTest extends BaseTest {

    @Test
    public void testOpen() {
        String titleText = new HomePage(getDriver())
                .openManage()
                .openSecurity()
                .getTitleText();

        Assert.assertEquals(titleText, "Security");
    }

    @Test
    public void testDisable() {
        boolean isCheckboxDisplayed = new HomePage(getDriver())
                .openManage()
                .openSecurity()
                .checkDisableRememberMe()
                .clickSave()
                .gotoHomePage()
                .clickUserAvatar()
                .signOut()
                .isRememberMeCheckboxDisplayed();

        Assert.assertFalse(isCheckboxDisplayed);
    }

    @Test
    public void testCheckKeepMeSignedInHelpText() {
        String helpText = new HomePage(getDriver())
                .openManage()
                .openSecurity()
                .clickQuestionMarkButton()
                .getQuestionMarkContent()
                .getText();

        Assert.assertTrue(helpText.contains("Select this option to remove"));
    }

    @Test
    public void testSecurityRealmDefaultValueAndAvailableOptions() {
        SecurityPage securityPage = new HomePage(getDriver())
                .openManage()
                .openSecurity();

        String actualDefault = securityPage.getSelectSecurityRealm();
        List<String> actualOptions = securityPage.getSecurityRealmOptions();
        List<String> expectedOptions = List.of("Delegate to servlet container", "Jenkins’ own user database", "LDAP", "None");

        Assert.assertEquals(actualDefault, "Jenkins’ own user database");
        Assert.assertEquals(actualOptions, expectedOptions);
    }

    @Test
    public void testByDefaultAllowAnonymousReadAccessIsUnchecked() {
        WebElement authorizationCheckbox = new HomePage(getDriver())
                .openManage()
                .openSecurity()
                .getAuthorizationCheckbox();

        Assert.assertFalse(authorizationCheckbox.isSelected());
    }

    @Test
    public void testEnableAllowAnonymousReadAccess() {
       WebElement authorizationCheckbox = new HomePage(getDriver())
                .openManage()
                .openSecurity()
                .checkAuthorizationCheckbox()
                .clickSave()
                .openSecurity()
                .getAuthorizationCheckbox();

       Assert.assertTrue(authorizationCheckbox.isSelected());
    }

}
