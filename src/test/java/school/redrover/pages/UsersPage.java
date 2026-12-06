package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

import java.util.ArrayList;
import java.util.List;

public class UsersPage extends BasePage {

    public UsersPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = ".jenkins-button--primary")
    private WebElement createUser;
    @FindBy(css = "#people tbody tr")
    private List<WebElement> listOfUsers;
    @FindBy(css = "#breadcrumbs > li")
    private WebElement firstBreadcrumb;
    @FindBy(className = "jenkins-app-bar__subtitle")
    private WebElement usersCount;

    public CreateUserPage clickCreateUser() {
        getWait5().until(ExpectedConditions.visibilityOf(createUser)).click();
        return new CreateUserPage(getDriver());
    }

    public UsersPage waitUntilUserCreated(String username) {
        getWait5().until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("#people a[href='user/" + username + "/']")
        ));
        return this;
    }

    public List<String> getUserList() {
        List<WebElement> rows = listOfUsers;
        List<String> userList = new ArrayList<>();

        for(WebElement row : rows) {
            String user = row.findElement(By.cssSelector("td:nth-child(2) a")).getText();
            userList.add(user);
        }
        return userList;
    }

    public String getFirstBreadcrumbText() {
        return firstBreadcrumb.getText();
    }

    public UserProfilePage openUser(String username) {
        getDriver().findElement(By.cssSelector("#people a[href='user/" + username + "/']")).click();
        return new UserProfilePage(getDriver());
    }

    public int getUsersCount() {
        return Integer.parseInt(usersCount.getText());
    }

    public boolean isUserPresent(String username) {
        return !getDriver().findElements(By.cssSelector("#people a[href='user/" + username + "/']")).isEmpty();
    }

}
