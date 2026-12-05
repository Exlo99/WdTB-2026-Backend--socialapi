package pl.wsb.socialapi.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.socialapi.profile.entity.UserProfile;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
}
