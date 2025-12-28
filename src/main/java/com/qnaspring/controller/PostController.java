package com.qnaspring.controller;

import com.qnaspring.model.Post;
import com.qnaspring.model.Reply;
import com.qnaspring.model.User;
import com.qnaspring.service.DataService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PostController {

    @Autowired
    private DataService dataService;

    @GetMapping({"/", "/list"})
    public String list(Model model) {
        model.addAttribute("postList", dataService.posts);
        return "list";
    }

    @GetMapping("/ask")
    public String askPage() {
        return "ask";
    }

    @PostMapping("/ask")
    public String doAsk(@RequestParam String title, @RequestParam String content, HttpSession session) {
        User user = (User) session.getAttribute("currentUser");
        if (title != null && !title.isEmpty() && content != null) {
            dataService.createPost(title, content, user.getUsername());
        }
        return "redirect:/list";
    }

    @GetMapping("/detail")
    public String detail(@RequestParam int id, Model model) {
        Post post = dataService.findPostById(id);
        if (post == null) {
            return "redirect:/list";
        }
        model.addAttribute("post", post);
        return "detail";
    }

    @PostMapping("/detail")
    public String addReply(@RequestParam int postId, @RequestParam String content, HttpSession session) {
        User user = (User) session.getAttribute("currentUser");
        Post post = dataService.findPostById(postId);

        if (post != null && content != null && !content.trim().isEmpty()) {
            post.addReply(new Reply(user.getUsername(), content));
        }
        return "redirect:/detail?id=" + postId;
    }
}