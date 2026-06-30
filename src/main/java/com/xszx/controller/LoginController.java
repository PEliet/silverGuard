package com.xszx.controller;

import com.xszx.beans.Admin;
import com.xszx.mapper.AdminMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LoginController {

    @Autowired
    private AdminMapper adminMapper;

    @RequestMapping("/")
    public String to_login() {
        return "login";
    }

    @RequestMapping("/login")
    public String login(String username, String password,Model model) {
        Admin admin = adminMapper.login(username, password);
        if (admin == null) {
            //后端给前端发送错误消息
            model.addAttribute("msg","用户名或密码错误");
            return "login";
        } else {
            System.out.println("登录成功");
            //跳转主页面
            return "redirect:/index";
        }
    }
}