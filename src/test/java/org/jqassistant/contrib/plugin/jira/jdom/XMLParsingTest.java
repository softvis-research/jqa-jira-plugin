package org.jqassistant.contrib.plugin.jira.jdom;

import org.jdom2.JDOMException;
import org.jqassistant.contrib.plugin.jira.configuration.Credentials;
import org.jqassistant.contrib.plugin.jira.configuration.JiraPluginConfiguration;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class XMLParsingTest {

    private static final String TEST_CONFIGURATION_FILE_NAME = "jdom/jira-plugin-configuration.xml";
    private static final String TEST_CONFIGURATION_WITHOUT_CREDENTIALS_FILE_NAME = "jdom/jira-plugin-configuration_without_credentials.xml";

    private XMLParser xmlParser = new XMLParser();

    @Test
    public void pluginConfigurationWithCredentials() throws JDOMException, IOException {

        JiraPluginConfiguration jiraPluginConfiguration = xmlParser.parseConfiguration(
                this.getClass().getClassLoader().getResourceAsStream(TEST_CONFIGURATION_FILE_NAME));

        assertEquals("http://localhost:32763", jiraPluginConfiguration.getUrl());

        Optional<Credentials> credentials = jiraPluginConfiguration.getCredentials();
        assertTrue(credentials.isPresent());
        assertEquals("testuser", credentials.get().getUser());
        assertEquals("secret", credentials.get().getPassword());


        assertEquals(2, jiraPluginConfiguration.getProjects().size());
        assertEquals("Project X", jiraPluginConfiguration.getProjects().get(0).getKey());
        assertEquals("Project Y", jiraPluginConfiguration.getProjects().get(1).getKey());
    }

    @Test
    public void pluginConfigurationWithoutCredentials() throws JDOMException, IOException {

        JiraPluginConfiguration jiraPluginConfiguration = xmlParser.parseConfiguration(
                this.getClass().getClassLoader().getResourceAsStream(TEST_CONFIGURATION_WITHOUT_CREDENTIALS_FILE_NAME));

        assertEquals("http://localhost:32763", jiraPluginConfiguration.getUrl());

        assertFalse(jiraPluginConfiguration.getCredentials().isPresent());

        assertEquals(2, jiraPluginConfiguration.getProjects().size());
        assertEquals("Project X", jiraPluginConfiguration.getProjects().get(0).getKey());
        assertEquals("Project Y", jiraPluginConfiguration.getProjects().get(1).getKey());
    }
}
