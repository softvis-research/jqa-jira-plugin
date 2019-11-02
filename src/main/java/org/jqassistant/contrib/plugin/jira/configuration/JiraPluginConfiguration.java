package org.jqassistant.contrib.plugin.jira.configuration;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Getter
public class JiraPluginConfiguration {

    private String url;
    private Optional<Credentials> credentials;
    private List<Project> projects;
}
