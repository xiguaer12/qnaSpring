package com.qnaspring.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
public class Post {
    private int id;
    private String title;
    private String content;
    private String author;
    private Date createTime;
    private List<Reply> replies = new ArrayList<>();

    public Post(int id, String title, String content, String author) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.author = author;
        this.createTime = new Date();
    }

    public void addReply(Reply reply) {
        this.replies.add(reply);
    }
}