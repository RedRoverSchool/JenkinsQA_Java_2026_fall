package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class NodesPage extends BasePage {

    public NodesPage(WebDriver driver) {super(driver);}

    public boolean getNodesTitle() {
        return getDriver().findElement(By.tagName("h1")).getText().contains("Nodes");
    }

    public List<String> getNodesHeaders() {
        return getWait2().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//table[@id='computers']/thead//th")))
                .stream()
                .map(WebElement::getText)
                .map(text -> text.replaceAll("[^A-Za-z ]", "").trim())
                .toList();
    }
    public String getNodeStatus() {
        return  getDriver().findElement(By.xpath(
                        "//table[@id='computers']//tr[starts-with(@id, 'node_')]//span[@class='jenkins-visually-hidden']"))
                .getAttribute("textContent");
    }
    public boolean isNodeInfoEmpty() {
        return getDriver().findElements(By.xpath(
                        "//table[@id='computers']//tr[starts-with(@id, 'node_')]/td[position() > 1 and position() < last()]"))
                .stream()
                .map(WebElement::getText)
                .anyMatch(String::isBlank);
    }
    public NewNodePage openNewNode() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='new']"))).click();
        return new NewNodePage(getDriver());
    }

    public List<String> getManageNodeText(String name) {
        WebElement nodeRow = getWait2().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@id='computers']//tr[contains(@id, '" + name + "')]")));
        List<WebElement> manageNodeLinks = nodeRow.findElements(
                By.xpath(".//a[contains(@href, '" + name + "')]"));
        return manageNodeLinks.stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }
    public NodesPage clickTheCreatedNode(String name) {
        getDriver().findElement(By.xpath("//button[contains(@data-href, '" + name + "')]")).click();
        return this;
    }
    public NodesPage clickTheNode(String name) {
        getWait2().until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '" + name + "') and normalize-space()='" + name + "']")
        )).click();
        return this;
    }

    public ConfigureNodePage openConfigure(String name) {
        getDriver().findElement(By.cssSelector("a.jenkins-dropdown__item[href$='configure']")).click();
        return new ConfigureNodePage(getDriver());
    }

    public NodesPage clickDeleteOnMenu() {
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-url='doDelete']"))).click();
        return this;
    }

    public NodesPage deleteNode(String name) {
        getDriver().findElement(By.xpath("//button[contains(@data-href, '" + name + "')]")).click();
        getWait2().until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '" + name + "') and normalize-space()='" + name + "']")
        )).click();
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-url='doDelete']"))).click();
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-id='ok']"))).click();
        getWait2().until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//table[@id='computers']//tr[contains(@id, '" + name + "')]")));
        return this;
    }
    public boolean isNodeNameDeleted(String name) {
        return getDriver().findElements(By.xpath("//table[@id='computers']//tr[contains(@id, '" + name + "')]")).isEmpty();
    }
    public NodesPage clickBuiltInNode() {
        getDriver().findElement(By.cssSelector("button.jenkins-menu-dropdown-chevron")).click();
        return this;
    }
    public List<String> getListOfMenuBuiltIn() {
        return getDriver().findElements(By.cssSelector("a.jenkins-dropdown__item")).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }
}
