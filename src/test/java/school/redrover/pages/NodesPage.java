package school.redrover.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import school.redrover.pages.common.BasePage;

import java.util.List;

public class NodesPage extends BasePage {

    @FindBy(tagName = "h1")
    private WebElement nodesTitle;

    @FindBy(xpath = "//table[@id='computers']/thead//th")
    private List<WebElement> nodesHeaders;

    @FindBy(xpath = "//table[@id='computers']//tr[starts-with(@id, 'node_')]//span[@class='jenkins-visually-hidden']")
    private WebElement nodeStatus;

    @FindBy(xpath = "//table[@id='computers']//tr[starts-with(@id, 'node_')]/td[position() > 1 and position() < last()]")
    private List<WebElement> nodeInfo;

    @FindBy(xpath = "//a[@href='new']")
    private WebElement newNode;

    @FindBy(css = "a.jenkins-dropdown__item[href$='configure']")
    private WebElement configureMenuItem;

    @FindBy(css = "button.jenkins-menu-dropdown-chevron")
    private WebElement builtInNode;

    @FindBy(css = "a.jenkins-dropdown__item")
    private WebElement builtInMenu;

    public NodesPage(WebDriver driver) {super(driver);}

    public boolean getNodesTitle() {
        getWait2().until(ExpectedConditions.visibilityOf(nodesTitle));
        return nodesTitle.getText().contains("Nodes");
    }

    public List<String> getNodesHeaders() {
        return getWait2().until(ExpectedConditions.visibilityOfAllElements(nodesHeaders))
                .stream()
                .map(WebElement::getText)
                .map(text -> text.replaceAll("[^A-Za-z ]", "").trim())
                .toList();
    }

    public String getNodeStatus() {
        getWait2().until(ExpectedConditions.visibilityOf(nodeStatus));
        return nodeStatus.getAttribute("textContent");
    }

    public boolean isNodeInfoEmpty() {
        return getWait2().until(ExpectedConditions.visibilityOfAllElements(nodeInfo
                        ))
                .stream()
                .map(WebElement::getText)
                .anyMatch(String::isBlank);
    }

    public NewNodePage openNewNode() {
        getWait2().until(ExpectedConditions.elementToBeClickable(newNode));
        newNode.click();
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
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@data-href, '" + name + "')]"))).click();
        return this;
    }

    public ConfigureNodePage openConfigure() {
        getWait2().until(ExpectedConditions.visibilityOf(configureMenuItem));
        configureMenuItem.click();
        return new ConfigureNodePage(getDriver());
    }

    public boolean isNodeNameDeleted(String name) {
        return getDriver().findElements(By.xpath("//table[@id='computers']//tr[contains(@id, '" + name + "')]")).isEmpty();
    }

    public NodesPage clickBuiltInNode() {
        getWait2().until(ExpectedConditions.visibilityOf(builtInNode));
        builtInNode.click();
        return this;
    }

    public List<String> getListOfMenuBuiltIn() {
        return getWait2().until(ExpectedConditions.visibilityOfAllElements(builtInMenu)).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }
}
