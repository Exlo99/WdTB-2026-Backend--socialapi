package pl.wsb.socialapi.post.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.socialapi.post.dto.ActiveReactionReportDTO;
import pl.wsb.socialapi.post.dto.NewSocialPostRequestDTO;
import pl.wsb.socialapi.post.dto.SocialPostResponseDTO;
import pl.wsb.socialapi.post.entity.SocialPost;
import pl.wsb.socialapi.post.repository.SocialPostRepository;
import pl.wsb.socialapi.profile.entity.UserProfile;
import pl.wsb.socialapi.profile.repository.UserProfileRepository;
import pl.wsb.socialapi.reaction.repository.ReactionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class SocialPostService {

    private final SocialPostRepository socialPosts;
    private final UserProfileRepository profiles;
    private final ReactionRepository reactions;

    public SocialPostService(SocialPostRepository socialPosts,
                             UserProfileRepository profiles,
                             ReactionRepository reactions) {
        this.socialPosts = socialPosts;
        this.profiles = profiles;
        this.reactions = reactions;
    }

    public List<SocialPostResponseDTO> all() {
        return socialPosts.findAll().stream()
                .map(SocialPostResponseDTO::from)
                .toList();
    }

    public SocialPostResponseDTO byId(Long id) {
        SocialPost post = socialPosts.findById(id)
                .orElseThrow(() -> new SocialPostNotFoundException(id));
        return SocialPostResponseDTO.from(post);
    }

    @Transactional
    public SocialPostResponseDTO create(NewSocialPostRequestDTO request) {
        UserProfile author = profiles.findById(request.getAuthorProfileId())
                .orElseThrow(() -> new UserProfileNotFoundException(request.getAuthorProfileId()));

        SocialPost post = new SocialPost(
                request.getContent(),
                request.getStatus(),
                LocalDateTime.now(),
                0,
                0,
                author
        );

        SocialPost saved = socialPosts.save(post);
        return SocialPostResponseDTO.from(saved);
    }

    public List<ActiveReactionReportDTO> activeReactionReport() {
        return reactions.summarizeActiveReactionsByPost().stream()
                .map(ActiveReactionReportDTO::from)
                .toList();
    }
}
