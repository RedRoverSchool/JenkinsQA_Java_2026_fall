package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class PluginsPage extends BasePage{

    private static final String MANAGE_URL_PART = "/manage/";
    private static final String PLUGIN_MANAGER_URL_PART = "/manage/pluginManager/";
    private static final String PLUGIN_DOCUMENTATION_URL = "https://plugins.jenkins.io/";

    public PluginsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "root-action-ManageJenkinsAction")
    private WebElement manageJenkinsButton;

    @FindBy(css = "div.jenkins-section__item a[href*='pluginManager']")
    private WebElement pluginsIcon;

    @FindBy(css = "h1")
    private WebElement pageTitle;

    @FindBy(id = "filter-box")
    private WebElement searchInput;

    @Step("Открыть раздел Plugins")
    public PluginsPage openPluginManagerPage() {
        getWait2().until(ExpectedConditions.elementToBeClickable(manageJenkinsButton)).click();
        getWait5().until(ExpectedConditions.urlContains(MANAGE_URL_PART));

        getWait2().until(ExpectedConditions.elementToBeClickable(pluginsIcon)).click();
        getWait5().until(ExpectedConditions.urlContains(PLUGIN_MANAGER_URL_PART));

        getWait2().until(ExpectedConditions.visibilityOf(pageTitle));

        return this;
    }

    @Step("Проверить, что открыта страница Plugin Manager")
    public boolean isPluginManagerPageOpened() {
        return getCurrentUrl().contains(PLUGIN_MANAGER_URL_PART)
                && pageTitle.isDisplayed();
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }

    @Step("Открыть документацию первого плагина")
    public PluginsPage clickFirstPluginDocumentationLink() {
        WebElement firstPluginLink = getWait5().until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("a[href^='" + PLUGIN_DOCUMENTATION_URL + "']")
                )
        );

        String originalWindow = getDriver().getWindowHandle();
        firstPluginLink.click();

        getWait5().until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String windowHandle : getDriver().getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                getDriver().switchTo().window(windowHandle);
                break;
            }
        }

        getWait5().until(ExpectedConditions.urlContains(PLUGIN_DOCUMENTATION_URL));

        return this;
    }

    @Step("Найти плагин: {pluginName}")
    public PluginsPage searchPlugin(String pluginName) {
        getWait2().until(ExpectedConditions.visibilityOf(searchInput));
        searchInput.clear();
        searchInput.sendKeys(pluginName);

        return this;
    }

    @Step("Проверить, что плагин {pluginId} отображается в результатах поиска")
    public boolean isPluginSearchResultDisplayed(String pluginId) {
        By pluginLocator = By.cssSelector(
                "a[href='" + PLUGIN_DOCUMENTATION_URL + pluginId + "']"
        );

        try {
            return getWait5()
                    .until(ExpectedConditions.visibilityOfElementLocated(pluginLocator))
                    .isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
import school.redrover.pages.common.BasePage;

public class PluginsPage extends BasePage {
    public PluginsPage(WebDriver driver) {super(driver);}
}
