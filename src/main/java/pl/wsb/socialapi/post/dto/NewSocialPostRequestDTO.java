package pl.wsb.socialapi.post.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import pl.wsb.socialapi.post.entity.PostStatus;

/** Data accepted when a client creates a new social post. */
public class NewSocialPostRequestDTO {

    @NotBlank(message = "Post content must not be blank.")
    @Size(max = 500, message = "Post content must not exceed 500 characters.")
    private String content;

    @NotNull(message = "Author profile ID is required.")
    @Positive(message = "Author profile ID must be positive.")
    private Long authorProfileId;

    @NotNull(message = "Post status is required.")
    private PostStatus status;

    public NewSocialPostRequestDTO() {
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getAuthorProfileId() {
        return authorProfileId;
    }

    public void setAuthorProfileId(Long authorProfileId) {
        this.authorProfileId = authorProfileId;
    }

    public PostStatus getStatus() {
        return status;
    }

    public void setStatus(PostStatus status) {
        this.status = status;
    }
}
