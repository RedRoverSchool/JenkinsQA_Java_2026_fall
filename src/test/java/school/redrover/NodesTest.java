package school.redrover;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;
import school.redrover.pages.NodesPage;

import java.util.List;

public class NodesTest extends BaseTest {
    private final static String NODE_NAME = "TestAgent";
    private final static String DESCRIPTION = "windows-тачка";
    private final static String REMOTE_ROOT_DIRECTORY = "c:\\jenkins";
    private final static String LABEL_STRING = "windows";

    @Test
    public void testOpenManageNodesPage() {
        boolean isHeaderCorrect = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .getNodesTitle();

        Assert.assertTrue(isHeaderCorrect);
    }

    @Ignore
    @Test(dependsOnMethods = "testOpenManageNodesPage")
    public void testNodeInformationInNodesTable() {
        NodesPage nodesPage = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes();
        List <String> headers = nodesPage
                .getNodesHeaders();
        String nodeStatus = nodesPage
               .getNodeStatus();
        boolean hasEmptyNodeInfo = nodesPage
                .isNodeInfoEmpty();

        Assert.assertTrue(headers.containsAll(List.of("Name", "Architecture", "Free Disk Space", "Response Time")));
        Assert.assertTrue(nodeStatus.contains("online") || nodeStatus.contains("offline"));
        Assert.assertFalse(hasEmptyNodeInfo);
    }

    @Test(dependsOnMethods = "testNodeInformationInNodesTable")
    public void testCreate() {
        List<String> manageNodeText = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .openNewNode()
                .createPermanentAgent(NODE_NAME)
                .getManageNodeText(NODE_NAME);

        Assert.assertTrue(manageNodeText.contains(NODE_NAME));
    }

    @Ignore
    @Test(dependsOnMethods = "testCreate")
    @Test(dependsOnMethods = {"testCreate"})
    public void testConfigure() {
        String title = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .clickTheCreatedNode(NODE_NAME)
                .openConfigure(NODE_NAME)
                .setNodeDescription(DESCRIPTION)
                .setRemoteRootDescription(REMOTE_ROOT_DIRECTORY)
                .setLabelString(LABEL_STRING)
                .setUsage()
                .setLaunchMethod()
                .clickSaveButton()
                .getAgentTitle();

        Assert.assertEquals(title, "Agent " + NODE_NAME);
    }

    @Ignore
    @Test(dependsOnMethods = "testConfigure")
    public void testDeleteFromConfigurePage() {
        openNodesPage();
        getDriver().findElement(By.xpath("//button[contains(@data-href, '" + NODE_NAME + "')]")).click();
        getWait2().until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, '" + NODE_NAME + "') and normalize-space()='" + NODE_NAME + "']")
        )).click();
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-url='doDelete']"))).click();
        getWait2().until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-id='ok']"))).click();
        getWait2().until(ExpectedConditions.invisibilityOfElementLocated(NODE_NAME_ROW));
        boolean isNodeNameDeleted = getDriver().findElements(NODE_NAME_ROW).isEmpty();

        Assert.assertTrue(isNodeNameDeleted);
    }

    @Ignore
    @Test(dependsOnMethods = "testOpenManageNodesPage")
    public void testVerifyNoDeleteOptionForBuiltInNode() {
        List<String> list = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .clickBuiltInNode()
                .getListOfMenuBuiltIn();
        for (String text : list) {
            Assert.assertNotEquals(text, "Delete Agent");
        }
    }
    @Test(dependsOnMethods = "testVerifyNoDeleteOptionForBuiltInNode")
    public void testDeleteFromNodesPage() {
        boolean nodeNameDeleted = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                //.clickTheCreatedNode(NODE_NAME)
                //.clickDeleteOnMenu()
                .deleteNode(NODE_NAME)
                .isNodeNameDeleted(NODE_NAME);

        Assert.assertTrue(nodeNameDeleted);
    }
}
