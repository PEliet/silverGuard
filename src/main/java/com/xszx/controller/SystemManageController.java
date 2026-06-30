package com.xszx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class SystemManageController {
    @RequestMapping("/to_setting")
    public String toSetting() {
        return "pages/threshold";
    }
}
