package pl.wsb.socialapi.post.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.socialapi.post.entity.SocialPost;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1SocialPostRepositoryTest {

    @Autowired
    private SocialPostRepository socialPosts;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Posty profilu o podanej nazwie użytkownika, od najnowszego")
    void findsPostsByAuthorUsernameFromNewest() {
        List<SocialPost> found = socialPosts.findByAuthor_UsernameOrderByCreatedAtDesc("alex_dev");

        assertThat(found).hasSize(2);
        assertThat(found.get(0).getContent())
                .isEqualTo("A newer post by Alex for the P1 query test.");
        assertThat(found.get(1).getContent())
                .isEqualTo("Hello SocialAPI! My first post.");
    }
}
