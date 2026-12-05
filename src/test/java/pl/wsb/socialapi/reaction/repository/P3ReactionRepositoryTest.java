package pl.wsb.socialapi.reaction.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3ReactionRepositoryTest {

    @Autowired
    private ReactionRepository reactions;

    @Test
    @DisplayName("P3 Zestawienie liczby aktywnych reakcji dla każdego posta")
    void summarizesActiveReactionsByPost() {
        List<PostReactionSummary> result = reactions.summarizeActiveReactionsByPost();

        assertThat(result).hasSize(2);

        assertThat(result.get(0).getPostId()).isEqualTo(1L);
        assertThat(result.get(0).getPostContent())
                .isEqualTo("Hello SocialAPI! My first post.");
        assertThat(result.get(0).getReactionCount()).isEqualTo(2L);

        assertThat(result.get(1).getPostId()).isEqualTo(2L);
        assertThat(result.get(1).getPostContent())
                .isEqualTo("Working on a new project today.");
        assertThat(result.get(1).getReactionCount()).isEqualTo(1L);
    }
}
