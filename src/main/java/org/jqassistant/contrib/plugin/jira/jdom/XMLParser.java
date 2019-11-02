package org.jqassistant.contrib.plugin.jira.jdom;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;
import org.jqassistant.contrib.plugin.jira.configuration.Credentials;
import org.jqassistant.contrib.plugin.jira.configuration.JiraPluginConfiguration;
import org.jqassistant.contrib.plugin.jira.configuration.Project;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * The {@link XMLParser} class contains two functions which parse the configuration file for the Jira plugin.
 * Therefore, JDOM is used as the XML library of choice.
 *
 * @see <a href="http://www.jdom.org">JDOM</a>
 */
public class XMLParser {

    private static final String URL_ELEMENT_NAME = "url";

    private static final String PROJECTS_ELEMENT_NAME = "projects";

    private static final String CREDENTIALS_ELEMENT_NAME = "credentials";

    private static final String USERNAME_ELEMENT_NAME = "username";
    private static final String PASSWORD_ELEMENT_NAME = "password";

    private static final String PROJECT_KEY_ELEMENT_NAME = "key";

    /**
     * Parses the plugin configuration file.
     *
     * @param inputStream The InputStream that shall be used.
     * @return The Jira plugin configuration.
     * @throws JDOMException If XML parsing failed.
     * @throws IOException   If reading the config file failed.
     */
    public JiraPluginConfiguration parseConfiguration(InputStream inputStream) throws JDOMException, NullPointerException, IOException {

        SAXBuilder builder = new SAXBuilder();
        Document document = builder.build(inputStream);

        String jiraUrl = this.parseJiraUrl(document);
        Optional<Credentials> xmlCredentials = this.parseCredentials(document);
        List<Project> projectList = this.parseJiraProjects(document);

        return new JiraPluginConfiguration(jiraUrl, xmlCredentials, projectList);
    }


    private String parseJiraUrl(Document document) {

        return document.getRootElement().getChildText(URL_ELEMENT_NAME);
    }

    private Optional<Credentials> parseCredentials(Document document) {

        Element credentialsElement = document.getRootElement().getChild(CREDENTIALS_ELEMENT_NAME);

        if (credentialsElement == null) {
            return Optional.empty();
        }

        String username = credentialsElement.getChildText(USERNAME_ELEMENT_NAME);
        String password = credentialsElement.getChildText(PASSWORD_ELEMENT_NAME);

        return Optional.of(new Credentials(username, password));
    }

    private List<Project> parseJiraProjects(Document document) {

        List<Project> projectList = new ArrayList<>();

        for (Element jiraProject : document.getRootElement().getChild(PROJECTS_ELEMENT_NAME).getChildren()) {

            String key = jiraProject.getChildText(PROJECT_KEY_ELEMENT_NAME);

            projectList.add(new Project(key));
        }

        return projectList;
    }
}
