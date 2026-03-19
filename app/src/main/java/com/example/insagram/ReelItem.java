package com.example.insagram;

public class ReelItem {
    private String videoUrl;
    private String username;
    private String caption;
    private String likeCount;
    private String commentCount;
    private String repostCount;

    public ReelItem(String videoUrl, String username, String caption,
                    String likeCount, String commentCount, String repostCount) {
        this.videoUrl = videoUrl;
        this.username = username;
        this.caption = caption;
        this.likeCount = likeCount;
        this.commentCount = commentCount;
        this.repostCount = repostCount;
    }

    public String getVideoUrl()      { return videoUrl; }
    public String getUsername()      { return username; }
    public String getCaption()       { return caption; }
    public String getLikeCount()     { return likeCount; }
    public String getCommentCount()  { return commentCount; }
    public String getRepostCount()   { return repostCount; }
}
