package pl.wsb.socialapi.comment.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.socialapi.comment.entity.PostComment;
import pl.wsb.socialapi.post.entity.PostStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2PostCommentRepositoryTest {

    @Autowired
    private PostCommentRepository comments;

    @Test
    @DisplayName("P2 Aktywne komentarze należące do opublikowanych postów")
    void findsActiveCommentsForPublishedPosts() {
        List<PostComment> found = comments.findActiveCommentsForPostStatus(PostStatus.PUBLISHED);

        assertThat(found).hasSize(3);
        assertThat(found).allSatisfy(comment -> {
            assertThat(comment.getActive()).isTrue();
            assertThat(comment.getPost().getStatus()).isEqualTo(PostStatus.PUBLISHED);
        });
    }
}
