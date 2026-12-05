package pl.wsb.socialapi.reaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.socialapi.reaction.entity.Reaction;

import java.util.List;

public interface ReactionRepository extends JpaRepository<Reaction, Long> {

    // P3: number of active reactions for each post that has at least one active reaction.
    @Query("""
            select r.post.id as postId,
                   r.post.content as postContent,
                   count(r) as reactionCount
            from Reaction r
            where r.active = true
            group by r.post.id, r.post.content
            order by count(r) desc, r.post.id asc
            """)
    List<PostReactionSummary> summarizeActiveReactionsByPost();
}
