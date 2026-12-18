package school.redrover;

import org.testng.Assert;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;

import java.util.List;

public class ProfileTest extends BaseTest {

    private static final List<String> EXPECTED_TITLES = List.of(
            "Profile", "Builds", "My Views", "Account", "Appearance",
            "Preferences", "Security", "Experiments", "Credentials"
    );

    @Test
    public void testProfileMenu() {

        List<String> actualTitles =
                new HomePage(getDriver())
                        .openUserProfile()
                        .getMenuTitles();

        Assert.assertEquals(actualTitles, EXPECTED_TITLES);
    }
}
