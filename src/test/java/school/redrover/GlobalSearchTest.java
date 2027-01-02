package school.redrover;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;
import school.redrover.pages.components.SearchComponent;

import java.util.List;
import java.util.Locale;

public class GlobalSearchTest extends BaseTest {

    private static final String SEARCH_WORD = "item";
    private static final String MODIFY_SEARCH_WORD = "ends";
    private static final String[] ITEMS_TO_CREATE = {
            "has item inside",
            "no match here",
            "ends with item"
    };

    private void createPipelineJob(String itemName) {
        new HomePage(getDriver())
                .clickNewItem()
                .inputProjectName(itemName)
                .selectPipelineAndClickOk()
                .gotoHomePage();
    }

    private void createSeveralPipelineJobs(String[] items) {
        for (String itemName : items) {
            createPipelineJob(itemName);
        }
    }

    @Test
    public void testSearchPipelineQuery() {
        createSeveralPipelineJobs(ITEMS_TO_CREATE);

        List<WebElement> searchResults = new SearchComponent(getDriver())
                .clickSearchBtn()
                .fillInputField(SEARCH_WORD)
                .getSearchResults();

        for (WebElement element : searchResults) {
            Assert.assertTrue(element.getText().contains(SEARCH_WORD));
        }
    }

    @Test(dependsOnMethods = "testSearchPipelineQuery")
    public void testNegativeLongQuery() {
        String longQuery = "a".repeat(300);

        String searchResult = new SearchComponent(getDriver())
                .clickSearchBtn()
                .fillInputField(longQuery)
                .getNegativeSearchResults();

        Assert.assertTrue(searchResult.contains("No results for"));
    }

    @Test(dependsOnMethods = "testNegativeLongQuery")
    public void testModifyQuery() {

        List<WebElement> modifySearchResults = new SearchComponent(getDriver())
                .clickSearchBtn()
                .fillInputField(SEARCH_WORD)
                .fillInputField(MODIFY_SEARCH_WORD)
                .getSearchResults();

        for (WebElement result : modifySearchResults) {
            Assert.assertTrue(result.getText().toLowerCase(Locale.ROOT).contains(MODIFY_SEARCH_WORD));
        }
    }

    @Test(dependsOnMethods = "testModifyQuery")
    public void testNavigateToJobFromSearch() {

        String searchResult = new SearchComponent(getDriver())
                .clickSearchBtn()
                .fillInputField(MODIFY_SEARCH_WORD)
                .clickSearchResult(MODIFY_SEARCH_WORD)
                .getMainHeading();

        Assert.assertTrue(searchResult.contains(MODIFY_SEARCH_WORD));
    }
}