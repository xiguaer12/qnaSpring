package com.qnaspring.controller;

import com.qnaspring.model.User;
import com.qnaspring.service.DataService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

@Controller
public class AuthController {

    @Autowired
    private DataService dataService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String captcha,
                          HttpSession session,
                          Model model) {

        String correctCode = (String) session.getAttribute("SESSION_CAPTCHA_KEY");
        session.removeAttribute("SESSION_CAPTCHA_KEY"); // 验证码一次性有效

        // 1. 验证码检查
        if (correctCode == null || !correctCode.equalsIgnoreCase(captcha)) {
            model.addAttribute("error", "验证码错误");
            model.addAttribute("lastUsername", username);
            return "login";
        }

        // 2. 账号密码检查
        User user = dataService.findUser(username, password);
        if (user != null) {
            session.setAttribute("currentUser", user);
            return "redirect:/list";
        } else {
            model.addAttribute("error", "用户名或密码错误");
            model.addAttribute("lastUsername", username);
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/captcha")
    public void getCaptcha(HttpServletResponse response, HttpSession session) throws IOException {
        response.setContentType("image/png");
        // 禁用缓存
        response.setHeader("Pragma", "No-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);

        int width = 100, height = 38;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();

        // 背景
        g.setColor(new Color(240, 240, 240));
        g.fillRect(0, 0, width, height);

        // 字体 (使用通用逻辑，防止缺少文件)
        g.setFont(new Font("Arial", Font.BOLD, 24));

        String charStr = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 4; i++) {
            String charAt = String.valueOf(charStr.charAt(random.nextInt(charStr.length())));
            sb.append(charAt);
            g.setColor(new Color(random.nextInt(150), random.nextInt(150), random.nextInt(150)));
            g.drawString(charAt, 15 + (i * 20), 28);
        }

        // 干扰线
        g.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i < 10; i++) {
            g.drawLine(random.nextInt(width), random.nextInt(height),
                    random.nextInt(width), random.nextInt(height));
        }

        session.setAttribute("SESSION_CAPTCHA_KEY", sb.toString());
        g.dispose();
        ImageIO.write(image, "png", response.getOutputStream());
    }
}