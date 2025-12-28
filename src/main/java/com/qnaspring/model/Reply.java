package com.qnaspring.model;

import lombok.Data;
import java.util.Date;

@Data
public class Reply {
    private String author;
    private String content;
    private Date createTime;

    public Reply(String author, String content) {
        this.author = author;
        this.content = content;
        this.createTime = new Date();
    }
}