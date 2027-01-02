package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BaseConfigurationPage;

public class MultiConfigurationPage extends BaseConfigurationPage {
    private final By APPLAY_BUTTON = By.name("Apply");

    public MultiConfigurationPage(WebDriver driver) {
        super(driver);
    }

    public MultiConfigurationPage clickApplyButton() {
        getWait10().until(ExpectedConditions.elementToBeClickable(APPLAY_BUTTON)).click();

        return this;
    }


}
