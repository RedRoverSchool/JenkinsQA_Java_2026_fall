package school.redrover.pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.PipelineConfigurationPage;
import school.redrover.pages.common.BaseComponent;

import java.util.Objects;

public class QuestionMarkContentComponent extends BaseComponent {

    private final WebElement help;

    public QuestionMarkContentComponent(WebDriver driver, WebElement help) {
        super(driver);
        this.help = help;
    }

    public String getText() {
        return help.getText();
    }

    public boolean hasLinkContaining(String part) {
        return help.findElements(By.xpath(".//a[@href]")).stream()
                .map(a -> a.getAttribute("href"))
                .filter(Objects::nonNull)
                .anyMatch(h -> h.contains(part));
    }

}
