package school.redrover;

import org.testng.Assert;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.pages.PluginsPage;

public class ManageJenkinsPluginsTest extends BaseTest {

    private static final String PLUGIN_SEARCH_QUERY = "Git";
    private static final String GIT_CLIENT_PLUGIN_ID = "git-client";
    private static final String PLUGIN_DOCUMENTATION_URL = "https://plugins.jenkins.io/";

    @Test
    public void testOpenPluginsSection() {
        PluginsPage pluginsPage = new PluginsPage(getDriver())
                .openPluginManagerPage();

        Assert.assertTrue(pluginsPage.isPluginManagerPageOpened());
        Assert.assertEquals(pluginsPage.getPageTitle(), "Plugins");
    }

    @Test
    public void testOpenPluginDocumentation() {
        PluginsPage pluginsPage = new PluginsPage(getDriver())
                .openPluginManagerPage()
                .clickFirstPluginDocumentationLink();

        Assert.assertTrue(
                pluginsPage.getCurrentUrl().startsWith(PLUGIN_DOCUMENTATION_URL));
    }

    @Test
    public void testSearchPlugin() {
        PluginsPage pluginsPage = new PluginsPage(getDriver())
                .openPluginManagerPage()
                .searchPlugin(PLUGIN_SEARCH_QUERY);

        Assert.assertTrue(
                pluginsPage.isPluginSearchResultDisplayed(GIT_CLIENT_PLUGIN_ID));
    }
}
