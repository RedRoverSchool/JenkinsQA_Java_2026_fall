package school.redrover;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;
import school.redrover.pages.SecurityPage;

import java.util.List;


public class ManageJenkinsSecurityTest extends BaseTest {

    @Test
    public void testOpen() throws InterruptedException {
        String titleText = new HomePage(getDriver())
                .openManage()
                .openSecurity()
                .getTitleText();

        Assert.assertEquals(titleText, "Security");
    }

    @Test
    public void testDisable() throws InterruptedException {
        boolean isCheckboxDisplayed = new HomePage(getDriver())
                .openManage()
                .openSecurity()
                .checkDisableRememberMe()
                .clickSave()
                .gotoHomePage()
                .clickSignOut()
                .isRememberMeCheckboxDisplayed();

        Assert.assertFalse(isCheckboxDisplayed);
    }

    @Test
    public void testSecurityRealmDefaultValueAndAvailableOptions() throws InterruptedException {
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
    public void testByDefaultAllowAnonymousReadAccessIsUnchecked() throws InterruptedException {
        WebElement authorizationCheckbox = new HomePage(getDriver())
                .openManage()
                .openSecurity()
                .getAuthorizationCheckbox();

        Assert.assertFalse(authorizationCheckbox.isSelected());
    }
    @Ignore // игнорируем до разрешения Сергея, тест ломает все тесты.
    @Test
    public void testEnableAllowAnonymousReadAccess() throws InterruptedException {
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
