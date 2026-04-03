package yago.ferreira.spotfy.openfeing.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import yago.ferreira.spotfy.openfeing.client.SpotfyClient;
import yago.ferreira.spotfy.openfeing.domain.album.AlbumResponse;

@RestController
@RequestMapping("/v1")
public class AlbumController {

    private final SpotfyClient spotfyClient;

    public AlbumController(SpotfyClient spotfyClient) {
        this.spotfyClient = spotfyClient;
    }

    @GetMapping("/albums")
    public ResponseEntity<AlbumResponse> getAlbums() {
        return ResponseEntity.ok(spotfyClient.getNewReleases());
    }
}
