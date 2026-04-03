package yago.ferreira.spotfy.openfeing.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import yago.ferreira.spotfy.openfeing.domain.login.LoginRequest;
import yago.ferreira.spotfy.openfeing.domain.login.LoginResponse;

@FeignClient(
        name = "AuthSpotfyClient",
        url = "https://accounts.spotify.com"
)
public interface AuthSpotfyClient {
    @PostMapping(value = "/api/token", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    LoginResponse generateToken(@RequestBody LoginRequest loginRequest);
}
