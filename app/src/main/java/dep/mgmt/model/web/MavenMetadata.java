package dep.mgmt.model.web;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MavenMetadata(
        String groupId,
        String artifactId,
        Versioning versioning
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Versioning(
            Versions versions
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Versions(

            @JacksonXmlElementWrapper(useWrapping = false)
            @JacksonXmlProperty(localName = "version")
            List<String> version

    ) {}
}

