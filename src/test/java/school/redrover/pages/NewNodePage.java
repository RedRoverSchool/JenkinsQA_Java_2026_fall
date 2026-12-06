package school.redrover.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

public class NewNodePage extends BasePage {

    @FindBy(xpath = "//input[@id='name']")
    private WebElement nodeNameField;

    @FindBy(xpath = "//label[@class='jenkins-radio__label' and text()='Permanent Agent']")
    private WebElement radioButton;

    @FindBy(xpath = "//button[@value='Create']")
    private WebElement createButton;

    @FindBy(xpath = "//button[@value='Save']")
    private WebElement saveButton;

    public NewNodePage(WebDriver driver) {super(driver);}

    public NewNodePage fillInTheNameField(String name) {
        getWait2().until(ExpectedConditions.visibilityOf(nodeNameField)).sendKeys(name);
        return this;
    }

    public NewNodePage clickRadioButton() {
        getWait2().until(ExpectedConditions.visibilityOf(radioButton));
        radioButton.click();
        return this;
    }

    public NewNodePage createPermanentAgent() {
        getWait2().until(ExpectedConditions.visibilityOf(createButton));
        createButton.click();
        return this;
    }

    public NodesPage savePermanentAgent() {
        getWait2().until(ExpectedConditions.visibilityOf(saveButton));
        saveButton.click();
        return new NodesPage(getDriver());
    }
}
