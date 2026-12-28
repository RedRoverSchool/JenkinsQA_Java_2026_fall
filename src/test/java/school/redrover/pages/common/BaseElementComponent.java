package school.redrover.pages.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BaseElementComponent extends BaseComponent {

    private final WebElement element;

    public BaseElementComponent(WebDriver driver, WebElement element) {
        super(driver);
        this.element = element;
    }

    protected WebElement getElement() {
        return element;
    }

}
