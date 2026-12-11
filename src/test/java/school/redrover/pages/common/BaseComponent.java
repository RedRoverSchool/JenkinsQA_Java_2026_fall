package school.redrover.pages.common;

import org.openqa.selenium.WebElement;

public abstract class BaseComponent {

    private final WebElement element;

    protected WebElement getElement() {
        return element;
    }

    public BaseComponent(WebElement element) {
        this.element = element;
    }
}
