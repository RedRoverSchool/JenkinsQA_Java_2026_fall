package school.redrover.pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.StatusPage;
import school.redrover.pages.common.BaseComponent;

import java.util.List;

public class SearchComponent extends BaseComponent {

    @FindBy(id = "root-action-SearchAction")
    private WebElement searchButton;

    @FindBy(id = "command-bar")
    private WebElement inputField;

    @FindBy(css = "#search-results a")
    private List<WebElement> positiveSearchResult;

    @FindBy(css = "#search-results span")
    private WebElement negativeSearchResult;

    public SearchComponent(WebDriver driver) {
        super(driver);
    }

    public SearchComponent clickSearchBtn() {
        getWait5().until(ExpectedConditions.elementToBeClickable(searchButton)).click();

        return this;
    }

    public SearchComponent fillInputField(String searchText) {
        getWait2().until(ExpectedConditions.visibilityOf(inputField)).clear();
        inputField.sendKeys(searchText);

        return this;
    }

    public List<WebElement> getSearchResults() {
        getWait5().until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//div[@id='search-results']/p[contains(text(), 'Items')]")));

        return getWait5().until(ExpectedConditions.visibilityOfAllElements(
                positiveSearchResult));
    }

    public String getNegativeSearchResults() {
        return getWait5().until(ExpectedConditions.visibilityOf(
                negativeSearchResult)).getText();
    }

    public StatusPage clickSearchResult(String jobName) {
        getWait2().until(ExpectedConditions.visibilityOfAllElements(positiveSearchResult.getFirst()));
        getWait2().until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='search-results']//a[contains(., '" + jobName + "')]"))).click();

        return new StatusPage(getDriver());
    }
}
