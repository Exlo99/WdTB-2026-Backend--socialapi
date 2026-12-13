package pl.wsb.socialapi.post.dto;

import pl.wsb.socialapi.post.entity.SocialPost;
import pl.wsb.socialapi.post.entity.PostStatus;

import java.time.LocalDateTime;

/** Public representation of a post returned by the REST API. */
public class SocialPostResponseDTO {

    private final Long id;
    private final String content;
    private final PostStatus status;
    private final LocalDateTime createdAt;
    private final String authorUsername;
    private final Integer likesCount;
    private final Integer commentCount;

    public SocialPostResponseDTO(Long id, String content, PostStatus status,
                                 LocalDateTime createdAt, String authorUsername,
                                 Integer likesCount, Integer commentCount) {
        this.id = id;
        this.content = content;
        this.status = status;
        this.createdAt = createdAt;
        this.authorUsername = authorUsername;
        this.likesCount = likesCount;
        this.commentCount = commentCount;
    }

    public static SocialPostResponseDTO from(SocialPost post) {
        return new SocialPostResponseDTO(
                post.getId(),
                post.getContent(),
                post.getStatus(),
                post.getCreatedAt(),
                post.getAuthor().getUsername(),
                post.getLikesCount(),
                post.getCommentCount()
        );
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public PostStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getAuthorUsername() {
        return authorUsername;
    }

    public Integer getLikesCount() {
        return likesCount;
    }

    public Integer getCommentCount() {
        return commentCount;
    }
}
