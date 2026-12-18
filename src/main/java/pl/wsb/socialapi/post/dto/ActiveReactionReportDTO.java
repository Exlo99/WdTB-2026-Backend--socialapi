package pl.wsb.socialapi.post.dto;

import pl.wsb.socialapi.reaction.repository.PostReactionSummary;

/** Public API representation of the LAB 04 P3 active-reaction report. */
public class ActiveReactionReportDTO {

    private final Long postId;
    private final String postContent;
    private final long reactionCount;

    public ActiveReactionReportDTO(Long postId, String postContent, long reactionCount) {
        this.postId = postId;
        this.postContent = postContent;
        this.reactionCount = reactionCount;
    }

    public static ActiveReactionReportDTO from(PostReactionSummary summary) {
        return new ActiveReactionReportDTO(
                summary.getPostId(),
                summary.getPostContent(),
                summary.getReactionCount()
        );
    }

    public Long getPostId() {
        return postId;
    }

    public String getPostContent() {
        return postContent;
    }

    public long getReactionCount() {
        return reactionCount;
    }
}
