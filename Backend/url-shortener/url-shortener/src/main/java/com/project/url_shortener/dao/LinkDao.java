package com.project.url_shortener.dao;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import lombok.Data;

import java.net.URI;
import java.net.URISyntaxException;

@Data
public class LinkDao {

    private Integer id;
    private String ogLink;
    private String shortCode;
    private String alias;
//    private Integer userId;
    private Integer clickCount;
    private Boolean isActive;
    private String shortUrl;

    @JsonIgnore
    @AssertTrue(message = "Enter a valid http or https URL")
    public boolean isOgLinkValid() {
        if (ogLink == null) return false;
        try {
            URI uri = new URI(ogLink);
            String scheme = uri.getScheme();
            return ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                    && uri.getRawAuthority() != null;
        } catch (URISyntaxException e) {
            return false;
        }
    }

}
