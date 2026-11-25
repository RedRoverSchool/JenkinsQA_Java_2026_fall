package school.redrover;

import org.testng.Assert;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;
import java.util.List;

public class NodesTest extends BaseTest {
    private final static String NODE_NAME = "TestAgent";

    @Test
    public void testOpenManageNodesPage() {
        boolean isHeaderCorrect = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .getNodesTitle();

        Assert.assertTrue(isHeaderCorrect, "Manage Nodes page is not opened");
    }

    @Test
    public void testNodeInformationInNodesTable() {
       List <String> headers = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .getNodesHeaders();
        String nodeStatus = new HomePage(getDriver())
               .openManageJenkinsAction()
               .openNodes()
               .getNodeStatus();
        boolean hasEmptyNodeInfo = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .isNodeInfoEmpty();

        Assert.assertTrue(headers.containsAll(List.of("Name", "Architecture", "Free Disk Space", "Response Time")),
                "Nodes table headers: " + headers);
        Assert.assertTrue(nodeStatus.contains("online") || nodeStatus.contains("offline"),
                "Unexpected node status: " + nodeStatus);
        Assert.assertFalse(hasEmptyNodeInfo, "Some node information is empty");
    }

    @Test
            //(dependsOnMethods = "testOpenManageNodesPage")
    public void testCreate() {
        List<String> manageNodeText = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .openNewNode()
                .createPermanentAgent(NODE_NAME)
                .getManageNodeText(NODE_NAME);

        Assert.assertTrue(manageNodeText.contains(NODE_NAME));
    }

    @Test(dependsOnMethods = {"testCreate"})
    public void testConfigure() {
        final String description = "windows-тачка";
        final String remoteRootDirectory = "c:\\jenkins";
        final String labelString = "windows";
        String title = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .openConfigure(NODE_NAME)
                .setNodeDescription(description)
                .setRemoteRootDescription(remoteRootDirectory)
                .setLabelString(labelString)
                .setUsage()
                .setLaunchMethod()
                .clickSaveButton()
                .getAgentTitle();

        Assert.assertEquals(title, "Agent " + NODE_NAME);
    }

    @Test(dependsOnMethods = "testConfigure")
    public void testDeleteFromConfigurePage() {
        boolean nodeNameDeleted = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .deleteNode(NODE_NAME)
                .isNodeNameDeleted(NODE_NAME);

        Assert.assertTrue(nodeNameDeleted);
    }

    @Test(dependsOnMethods = "testOpenManageNodesPage")
    public void testVerifyNoDeleteOptionForBuiltInNode() {
        List<String> list = new HomePage(getDriver())
                .openManageJenkinsAction()
                .openNodes()
                .getListOfMenuBuiltIn();
        for (String text : list) {
            Assert.assertNotEquals(text, "Delete Agent");
        }
    }
}
