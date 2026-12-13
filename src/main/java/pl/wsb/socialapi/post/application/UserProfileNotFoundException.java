package pl.wsb.socialapi.post.application;

public class UserProfileNotFoundException extends RuntimeException {

    public UserProfileNotFoundException(Long id) {
        super("User profile with id " + id + " was not found.");
    }
}
