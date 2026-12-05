package pl.wsb.socialapi.reaction.repository;

/** Interface projection for the P3 GROUP BY query. */
public interface PostReactionSummary {

    Long getPostId();

    String getPostContent();

    long getReactionCount();
}
