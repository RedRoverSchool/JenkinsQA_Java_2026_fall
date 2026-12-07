package school.redrover.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BaseModel;

public class DescriptionDialog extends BaseModel {

    @FindBy(className = "jenkins-dialog__title")
    private WebElement title;

    @FindBy(id = "description-textarea")
    private WebElement textArea;

    @FindBy(css = ".textarea-preview-container")
    private WebElement previewContainer;

    @FindBy(css = ".textarea-show-preview")
    private WebElement showPreviewLink;

    @FindBy(css = ".textarea-hide-preview")
    private WebElement hidePreviewLink;

    @FindBy(css = ".textarea-preview")
    private WebElement previewBlock;

    @FindBy(css = "button[data-id='cancel']")
    private WebElement cancelButton;

    @FindBy(css = "button[data-id='ok']")
    private WebElement saveButton;

    public DescriptionDialog(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public DescriptionDialog waitUntilOpened() {
        getWait2().until(ExpectedConditions.visibilityOf(title));
        return this;
    }

    public String getTitle() {
        return title.getText();
    }

    public WebElement getTextArea() {
        return textArea;
    }

    public WebElement getPreviewContainer() {
        return previewContainer;
    }

    public WebElement getShowPreviewLink() {
        return showPreviewLink;
    }

    public WebElement getHidePreviewLink() {
        return hidePreviewLink;
    }

    public WebElement getPreviewBlock() {
        return previewBlock;
    }

    public WebElement getCancelButton() {
        return cancelButton;
    }

    public WebElement getSaveButton() {
        return saveButton;
    }

    public DescriptionDialog clear() {
        textArea.clear();
        return this;
    }

    public DescriptionDialog setText(String text) {
        textArea.sendKeys(text);
        return this;
    }

    public HomePage clickSave() {
        saveButton.click();
        return new HomePage(getDriver());
    }
}