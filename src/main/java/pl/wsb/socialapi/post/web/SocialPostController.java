package pl.wsb.socialapi.post.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.socialapi.post.application.SocialPostService;
import pl.wsb.socialapi.post.dto.ActiveReactionReportDTO;
import pl.wsb.socialapi.post.dto.NewSocialPostRequestDTO;
import pl.wsb.socialapi.post.dto.SocialPostResponseDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class SocialPostController {

    private final SocialPostService service;

    public SocialPostController(SocialPostService service) {
        this.service = service;
    }

    @GetMapping
    public List<SocialPostResponseDTO> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public SocialPostResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @PostMapping
    public ResponseEntity<SocialPostResponseDTO> create(
            @Valid @RequestBody NewSocialPostRequestDTO request) {
        SocialPostResponseDTO created = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/reports/active-reactions")
    public List<ActiveReactionReportDTO> activeReactionReport() {
        return service.activeReactionReport();
    }
}
