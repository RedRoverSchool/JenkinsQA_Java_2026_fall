package school.redrover.pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import school.redrover.pages.FolderConfigurationPage;
import school.redrover.pages.common.BaseComponent;
import javax.swing.*;
import java.time.Duration;
import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

public class HealthMetricsComponent extends BaseComponent {
    private WebDriverWait wait5;
    private final WebDriver driver;

    protected WebDriverWait getWait5() {
        if (wait5 == null) {
            wait5 = new WebDriverWait(driver, Duration.ofSeconds(5));
        }

        return wait5;
    }

    public HealthMetricsComponent(WebElement element, WebDriver driver) {
        super(element);
        this.driver = driver;
    }

    public HealthMetricsComponent clickAddMetricButton() {
        getWait5().until(elementToBeClickable(By.cssSelector("button.jenkins-button.hetero-list-add"))).click();

        return this;
    }

    public HealthMetricsComponent selectChildItemWithWorstHealth() {
        getWait5().until(elementToBeClickable(By.xpath("//button[normalize-space()='Child item with worst health']"))).click();
        getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='_.recursive']")));
        return this;
    }

    public FolderConfigurationPage selectChildItemWithGivenName() {
        getWait5().until(elementToBeClickable(By.xpath("//button[normalize-space()='Child item with the given name']"))).click();
        getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='_.childName']")));
        return new FolderConfigurationPage(driver);
    }

    public FolderConfigurationPage clickRecursiveCheckbox() {
        getWait5().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("label.attach-previous"))).click();

        return new FolderConfigurationPage(driver);
    }

    public String getTextChildItemWithGivenName() {
        return getWait5().until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(@helpurl, 'childName')]/ancestor::div[@name='healthMetrics']")
        )).getText().trim();
    }

    public HealthMetricsComponent reorderHealthMetrics() {
        WebElement childItemWithGivenNameHandle =
                getWait5().until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(@helpurl, 'childName')]/ancestor::div[@name='healthMetrics']//div[@class='dd-handle']")));
        WebElement childItemWithWorstHealthHandle =
                getWait5().until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(@helpurl, 'recursive')]/ancestor::div[@name='healthMetrics']//div[@class='dd-handle']")));

        new Actions(driver)
                .scrollToElement(childItemWithWorstHealthHandle)
                .moveToElement(childItemWithWorstHealthHandle)
                .clickAndHold()
                .pause(Duration.ofMillis(300))
                .moveByOffset(0, -10)                          // старт перетаскивания
                .pause(Duration.ofMillis(200))
                .moveToElement(childItemWithGivenNameHandle, 0, -5)         // чуть выше центра верхней метрики
                .pause(Duration.ofMillis(300))
                .release()
                .perform();


        return this;
    }

    public List<String> getHealthMetricsNames() {
        return driver.findElements(By.xpath("//div[@name='healthMetrics']"))
                .stream()
                .map(WebElement::getText)
                .filter(text -> !text.isBlank())
                .toList();
    }
}
