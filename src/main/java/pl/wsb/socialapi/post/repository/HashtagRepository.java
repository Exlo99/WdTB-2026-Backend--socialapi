package pl.wsb.socialapi.post.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.socialapi.post.entity.Hashtag;

public interface HashtagRepository extends JpaRepository<Hashtag, Long> {
}
