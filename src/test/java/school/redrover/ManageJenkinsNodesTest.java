package school.redrover;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.HomePage;
import school.redrover.pages.NodesPage;

import java.util.List;

public class ManageJenkinsNodesTest extends BaseTest {
    private static final String NODE_NAME = "TestAgent";
    private static final String DESCRIPTION = "windows-тачка";
    private static final String REMOTE_ROOT_DIRECTORY = "c:\\jenkins";
    private static final String LABEL_STRING = "windows";
    private static final String USAGE = "Use this node as much as possible";
    private static final String LAUNCH_METHOD = "Launch agent by connecting it to the controller";
    private static final String ONLINE = "online";
    private static final String OFFLINE = "offline";
    private static final String DELETE_AGENT = "Delete Agent";

    @Test
    public void testOpenManageNodesPage() {
        boolean isHeaderCorrect = new HomePage(getDriver())
                .openManage()
                .openNodes()
                .getNodesTitle();

        Assert.assertTrue(isHeaderCorrect);
    }

    @Test(dependsOnMethods = "testOpenManageNodesPage")
    public void testNodeInformationInNodesTable() {
        NodesPage nodesPage = new HomePage(getDriver())
                .openManage()
                .openNodes();
        List <String> headers = nodesPage
                .getNodesHeaders();
        String nodeStatus = nodesPage
               .getNodeStatus();
        boolean hasEmptyNodeInfo = nodesPage
                .isNodeInfoEmpty();

        Assert.assertTrue(headers.containsAll(List.of("Name", "Architecture", "Free Disk Space", "Response Time")));
        Assert.assertTrue(nodeStatus.contains(ONLINE) || nodeStatus.contains(OFFLINE));
        Assert.assertFalse(hasEmptyNodeInfo);
    }

    @Test(dependsOnMethods = "testNodeInformationInNodesTable")
    public void testCreate() {
        List<String> manageNodeText = new HomePage(getDriver())
                .openManage()
                .openNodes()
                .openNewNode()
                .fillInTheNameField(NODE_NAME)
                .clickRadioButton()
                .createPermanentAgent()
                .savePermanentAgent()
                .getManageNodeText(NODE_NAME);

        Assert.assertTrue(manageNodeText.contains(NODE_NAME));
    }

    @Test(dependsOnMethods = "testCreate")
    public void testConfigure() {
        String title = new HomePage(getDriver())
                .openManage()
                .openNodes()
                .clickTheCreatedNode(NODE_NAME)
                .openConfigure()
                .setNodeDescription(DESCRIPTION)
                .setRemoteRootDescription(REMOTE_ROOT_DIRECTORY)
                .setLabelString(LABEL_STRING)
                .setUsage(USAGE)
                .setLaunchMethod(LAUNCH_METHOD)
                .clickSaveButton()
                .getAgentTitle();

        Assert.assertEquals(title, "Agent " + NODE_NAME);
    }

    @Ignore
    @Test(dependsOnMethods = "testConfigure")
    public void testVerifyNoDeleteOptionForBuiltInNode() {
        List<String> list = new HomePage(getDriver())
                .openManage()
                .openNodes()
                .clickBuiltInNode()
                .getListOfMenuBuiltIn();

        Assert.assertTrue(list.stream().noneMatch(text -> text.equals(DELETE_AGENT)));
    }

    @Ignore
    @Test(dependsOnMethods = "testVerifyNoDeleteOptionForBuiltInNode")
    public void testDeleteFromConfigurePage() {
        boolean nodeNameDeleted = new HomePage(getDriver())
                .openManage()
                .openNodes()
                .clickTheCreatedNode(NODE_NAME)
                .openConfigure()
                .clickDeleteOnLeftSideMenu()
                .deleteNode()
                .navigateBackToNodesPageWhenTheRowIsInvisible(NODE_NAME)
                .isNodeNameDeleted(NODE_NAME);

        Assert.assertTrue(nodeNameDeleted);
    }
}
