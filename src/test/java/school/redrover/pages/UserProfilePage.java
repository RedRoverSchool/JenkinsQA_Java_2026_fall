package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserProfilePage extends BasePage {
    public UserProfilePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "#main-panel > div:nth-child(4)")
    private WebElement userId;
    @FindBy(xpath = "//h1")
    private WebElement headingName;
    @FindBy(css = ".confirmation-link")
    private WebElement deleteLink;
    @FindBy(className = "jenkins-dialog__contents")
    private WebElement confirmationDialog;
    @FindBy(css = "button[data-id='ok']")
    private WebElement okButton;
    @FindBy(css = "#tasks .task-link .task-link-text")
    private List<WebElement> menuLinkTexts;
    @FindBy(xpath = "//div[contains(text(), 'Username:')]")
    private WebElement usernameBlock;

    public String getUserIdText() {
        return userId.getText();
    }

    public String getFullNameHeading() {
        return headingName.getText();
    }

    public static final String[] USER_MENU_ITEMS = {
                "builds",
                "my-views",
                "account",
                "appearance",
                "preferences",
                "security",
                "experiments",
                "credentials"
        };

    public UserProfilePage clickMenuItems(String username) {
        for (String item : USER_MENU_ITEMS) {
            getDriver().findElement(By.cssSelector("a[href='/user/" + username + "/" + item + "']")).click();
            if(item.equals("my-views")) {
                getDriver().navigate().back();
            }
        }
        return this;
    }

    public UserProfilePage clickDeleteLink() {
        deleteLink.click();
        return this;
    }

    public String getConfirmation() {
        return getWait5().until(ExpectedConditions.visibilityOf(confirmationDialog)).getText();
    }

    public HomePage confirmDelete() {
        okButton.click();
        getWait5().until(ExpectedConditions.invisibilityOf(confirmationDialog));
        return new HomePage(getDriver());
    }

    public List<String> getMenuTitles() {
        getWait2().until(ExpectedConditions.visibilityOf(usernameBlock));

        return getWait5().until(ExpectedConditions.visibilityOfAllElements(
                       menuLinkTexts))
                .stream()
                .map(el -> el.getText().trim())
                .toList();
    }
}
