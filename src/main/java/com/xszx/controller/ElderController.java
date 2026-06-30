package com.xszx.controller;

import com.xszx.beans.Elder;
import com.xszx.mapper.ElderMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import java.util.List;

@Controller
public class ElderController {
    @Resource
    private ElderMapper elderMapper;


    @RequestMapping("/getElderList")
    public String getElderList(Model model) {
        List<Elder> elderList = elderMapper.getElderList();
        model.addAttribute("elderList", elderList);
        return "pages/elder-info";
    }

    @RequestMapping("/to_addElder")
    public String to_addElder(){
        return "pages/addElder";
    }

    @RequestMapping("/addElder")
    public String addElder(Elder elder){
        elderMapper.addElder(elder);
        return "redirect:/getElderList";
    }

    @RequestMapping("/getElderById")
    public String getElderById(Model model,Integer id){
        Elder elder=elderMapper.getElderById(id);
        model.addAttribute("elder", elder);
        return "pages/updateElder";
    }

    @RequestMapping("/to_chat")
    public String to_chat(){
        return "pages/chat";
    }

    @RequestMapping("/deleteElderById")
    public String deleteElderById(int id){
        elderMapper.deleteElderById(id);
        return "redirect:/getElderList";
    }

    @RequestMapping("/getHealthData")
    public String getHealthData(){
        return "pages/health-data";
    }

    @RequestMapping("/getElder")
    public String getElder(Model model, String keyword){
        List<Elder> elderList = elderMapper.searchElder(keyword);
        model.addAttribute("elderList", elderList);
        model.addAttribute("keyword", keyword);
        return "pages/elder-info";
    }
}
