package yago.ferreira.spotfy.openfeing.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import yago.ferreira.spotfy.openfeing.client.AuthSpotfyClient;
import yago.ferreira.spotfy.openfeing.domain.login.LoginRequest;

@Component
public class SpotfyAuthInterceptor implements RequestInterceptor {

    @Value("${spotfy.grant.type}")
    private String grantType;

    @Value("${spotfy.client.id}")
    private String clientId;

    @Value("${spotfy.client.secret}")
    private String clientSecret;

    private String token;

    private final AuthSpotfyClient authSpotfyClient;

    public SpotfyAuthInterceptor(AuthSpotfyClient authSpotfyClient) {
        this.authSpotfyClient = authSpotfyClient;
    }

    @Override
    public void apply(RequestTemplate requestTemplate) {
        var loginRequest = new LoginRequest(grantType, clientId, clientSecret);

        if (token == null) {
            token = authSpotfyClient.generateToken(loginRequest).getAccessToken();
        }

        requestTemplate.header("Authorization", "Bearer " + token);
    }
}
