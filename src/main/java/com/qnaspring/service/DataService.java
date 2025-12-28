package com.qnaspring.service;

import com.qnaspring.model.Post;
import com.qnaspring.model.Reply;
import com.qnaspring.model.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class DataService {
    // 模拟数据库存储
    public final List<User> users = new CopyOnWriteArrayList<>();
    public final List<Post> posts = new CopyOnWriteArrayList<>();
    private final AtomicInteger postCount = new AtomicInteger(0);

    public DataService() {
        // 初始化用户
        users.add(new User("admin", "123456"));
        users.add(new User("user1", "111"));
        users.add(new User("newbie", "123"));

        // 初始化帖子
        createPost("Java中如何实现MVC?", "我想知道不使用框架怎么写MVC，求大佬指点。", "newbie")
                .addReply(new Reply("admin", "看我们的项目源码就知道了，最标准的原生实现。"));

        createPost("这就是传说中的毛玻璃特效吗？", "界面好漂亮，是哪位大神写的CSS？", "user1")
                .addReply(new Reply("admin", "是我写的，用了 backdrop-filter 属性。"));
    }

    public Post createPost(String title, String content, String author) {
        Post post = new Post(postCount.incrementAndGet(), title, content, author);
        posts.add(0, post); // 每次插到最前面
        return post;
    }

    public User findUser(String username, String password) {
        return users.stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    public Post findPostById(int id) {
        return posts.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
}