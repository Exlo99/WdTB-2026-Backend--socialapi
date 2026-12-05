package pl.wsb.socialapi.comment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.socialapi.comment.entity.PostComment;
import pl.wsb.socialapi.post.entity.PostStatus;

import java.util.List;

public interface PostCommentRepository extends JpaRepository<PostComment, Long> {

    // P2: active comments belonging to posts with the requested status.
    @Query("""
            select c
            from PostComment c
            join c.post p
            where p.status = :status
              and c.active = true
            order by c.createdAt desc
            """)
    List<PostComment> findActiveCommentsForPostStatus(@Param("status") PostStatus status);
}
