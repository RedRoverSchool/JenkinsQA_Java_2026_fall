package school.redrover.pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import school.redrover.pages.common.BaseComponent;

import java.util.List;
import java.util.Objects;

public class QuestionMarkContentComponent extends BaseComponent {

    public QuestionMarkContentComponent(WebElement element) {
        super(element);
    }

    public String getText() {
        return getElement().getText();
    }

    public List<String> getLinks() {
        return getElement().findElements(By.xpath(".//a[@href]")).stream()
                .map(a -> a.getDomProperty("href"))
                .filter(Objects::nonNull)
                .toList();
    }
}
