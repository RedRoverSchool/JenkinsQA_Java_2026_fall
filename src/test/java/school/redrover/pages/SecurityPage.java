package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import school.redrover.pages.common.BasePage;
import school.redrover.pages.components.QuestionMarkContentComponent;

import java.util.ArrayList;
import java.util.List;

public class SecurityPage extends BasePage {

    @FindBy(className = "jenkins-app-bar__content")
    private WebElement titleName;
    @FindBy(xpath = "//div[contains(text(),'Security Realm')]/..//select")
    private WebElement securityRealmDropdownMenu;
    @FindBy(name = "_.disableRememberMe")
    private WebElement disableRememberMeCheckbox;
    @FindBy(css = ".jenkins-submit-button")
    private WebElement securityRealmSaveButon;
    @FindBy(css = "input[name='_.allowAnonymousRead']")
    private WebElement anonymousReadAccessCheckbox;
    @FindBy(xpath = "//a[contains(@helpurl, 'disableRememberMe')]")
    private WebElement keepMeSignedInQuestionMark;
    @FindBy(xpath = "//a[contains(@helpurl, 'disableRememberMe')]/ancestor::div[contains(@class, 'help-sibling')]/following-sibling::div[contains(@class, 'help')][not(p[@class='jenkins-spinner'])]")
    private WebElement helpAreaDisplayBlock;
    @FindBy(css = "a[href='configureSecurity']")
    private WebElement securityMenuOption;

    public SecurityPage(WebDriver driver) {
        super(driver);
    }

    public String getTitleText() {
        return titleName.getText();
    }

    public String getSelectSecurityRealm() {
        Select selectRealm = new Select(securityRealmDropdownMenu);

        return selectRealm.getFirstSelectedOption().getText();
    }

    public List<String> getSecurityRealmOptions() {
        Select selectRealm = new Select(securityRealmDropdownMenu);
        List<WebElement> optionsRealm = selectRealm.getOptions();
        List<String> actualOptions = new ArrayList<>();
        for (WebElement option : optionsRealm) {
            actualOptions.add(option.getText());
        }
        return actualOptions;
    }

    public SecurityPage checkDisableRememberMe() {
        if (!disableRememberMeCheckbox.isSelected()) {
            disableRememberMeCheckbox.sendKeys(Keys.SPACE);
        }
       return this;
    }

    public ManageJenkinsPage clickSave() {
        WebElement saveButton = securityRealmSaveButon;
        saveButton.click();
        getWait5().until(ExpectedConditions.visibilityOf(securityMenuOption));

        return new ManageJenkinsPage(getDriver());
    }

    public WebElement getAuthorizationCheckbox() {
        return getWait10()
                .until(ExpectedConditions.visibilityOf(anonymousReadAccessCheckbox));

    }

    public SecurityPage checkAuthorizationCheckbox() {
        WebElement authorizationCheckbox = this.getAuthorizationCheckbox();
        if (!authorizationCheckbox.isSelected()) {
            authorizationCheckbox.sendKeys(Keys.SPACE);
        }

        return this;
    }

    public QuestionMarkContentComponent getQuestionMarkContent() {
        WebElement questionMarkContentText = getWait2().until(ExpectedConditions.visibilityOf(helpAreaDisplayBlock));
        return new QuestionMarkContentComponent(getDriver(), questionMarkContentText);
    }

    public SecurityPage clickQuestionMarkButton() {
        getWait2().until(ExpectedConditions.elementToBeClickable(keepMeSignedInQuestionMark)).click();
        return this;
    }
}
