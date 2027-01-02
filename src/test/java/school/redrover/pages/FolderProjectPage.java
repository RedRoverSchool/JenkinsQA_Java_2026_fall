package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BaseProjectPage;

public class FolderProjectPage extends BaseProjectPage {

    @FindBy(xpath = "//a[contains(@href, '/confirm-rename')]")
    private WebElement renameButton;

    public FolderProjectPage(WebDriver driver) {
        super(driver);
    }

    public String getMainHeading() {
        return getDriver().findElement(By.tagName("h1")).getText();
    }

    public FolderConfigurationPage openConfigure() {
        WebElement configureLink = getWait5().until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href$=configure]")));
        configureLink.click();
        getWait10().until(ExpectedConditions.stalenessOf(configureLink));

        return new FolderConfigurationPage(getDriver());
    }

    public NewItemPage clickNewItemFolder() {
        getDriver().findElement(By.cssSelector("a[href$='/newJob']")).click();
        getWait2().until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

        return new NewItemPage(getDriver());
    }

    public FolderProjectPage goToParentFolder(String folderName) {
        WebElement parentLink = getDriver().findElement(By.cssSelector("a[href$='/job/" + folderName + "/']"));
        parentLink.click();
        getWait2().until(ExpectedConditions.stalenessOf(parentLink));

        return new FolderProjectPage(getDriver());
    }

    public boolean isItemDisplayed(String itemName) {
        return !getDriver().findElements(By.cssSelector("a.jenkins-table__link[href$='job/" + itemName + "/']")).isEmpty();
    }

    public String getDescription() {
        return getDriver().findElement(By.id("view-message")).getText();
    }

    public RenamePage clickRenameInSidePanel() {
        getWait5().until(ExpectedConditions.elementToBeClickable(renameButton)).click();

        return new RenamePage(getDriver());
    }
}
