package pl.wsb.socialapi.post.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.socialapi.post.entity.SocialPost;

import java.util.List;

public interface SocialPostRepository extends JpaRepository<SocialPost, Long> {

    // P1: posts written by a profile, ordered from newest to oldest.
    List<SocialPost> findByAuthor_UsernameOrderByCreatedAtDesc(String username);

    // Kept from LAB 03: derived query through the author relationship.
    List<SocialPost> findByAuthor_Username(String username);
}
