package pl.wsb.socialapi.post.application;

public class SocialPostNotFoundException extends RuntimeException {

    public SocialPostNotFoundException(Long id) {
        super("Social post with id " + id + " was not found.");
    }
}
