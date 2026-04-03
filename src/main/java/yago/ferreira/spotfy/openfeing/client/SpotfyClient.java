package yago.ferreira.spotfy.openfeing.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import yago.ferreira.spotfy.openfeing.domain.album.AlbumResponse;

@FeignClient(
        name = "SpotfyClient",
        url = "https://api.spotify.com"
)
public interface SpotfyClient {
    @GetMapping("/v1/browse/new-releases")
    AlbumResponse getNewReleases();
}
