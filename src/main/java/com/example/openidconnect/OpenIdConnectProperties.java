package com.example.openidconnect;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "oidc")
public class OpenIdConnectProperties {
    private String openIdConnectEndpoint;
    private String openIdConnectClientId;
    private String openIdConnectClientSecret;

    public String getOpenIdConnectEndpoint() {
        return openIdConnectEndpoint;
    }

    public void setOpenIdConnectEndpoint(String openIdConnectEndpoint) {
        this.openIdConnectEndpoint = openIdConnectEndpoint;
    }

    public String getOpenIdConnectClientId() {
        return openIdConnectClientId;
    }

    public void setOpenIdConnectClientId(String openIdConnectClientId) {
        this.openIdConnectClientId = openIdConnectClientId;
    }

    public String getOpenIdConnectClientSecret() {
        return openIdConnectClientSecret;
    }

    public void setOpenIdConnectClientSecret(String openIdConnectClientSecret) {
        this.openIdConnectClientSecret = openIdConnectClientSecret;
    }
}
