package com.xszx.controller;

import com.xszx.beans.Camera;
import com.xszx.mapper.CameraMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import java.util.List;

@Controller
public class CameraController {
    @Resource
    private CameraMapper cameraMapper;

    @RequestMapping("/getCameraList")
    public String getCameraList(Model model) {
        List<Camera> cameraList = cameraMapper.getCameraList();
        model.addAttribute("cameraList", cameraList);
        return "pages/camera-info";
    }

    @RequestMapping("/to_addCamera")
    public String toAddCamera(Model model) {
        return "pages/addCamera";
    }

    @RequestMapping("/addCamera")
    public String addCamera(Camera camera) {
        cameraMapper.addCamera(camera);
        return "redirect:/getCameraList";
    }

    @RequestMapping("/deleteCamera")
    public String deleteCamera(String c_name) {
        cameraMapper.deleteCamera(c_name);
        return "redirect:/getCameraList";
    }

    @RequestMapping("/searchCamera")
    public String searchCamera(String keyword, Model model) {
        List<Camera> cameraList = cameraMapper.searchCamera(keyword);
        model.addAttribute("cameraList", cameraList);
        model.addAttribute("keyword", keyword);
        return "pages/camera-info";
    }
}
