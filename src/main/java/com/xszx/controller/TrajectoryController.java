package com.xszx.controller;

import com.xszx.beans.Elder;
import com.xszx.beans.Trajectory;
import com.xszx.mapper.ElderMapper;
import com.xszx.mapper.TrajectoryMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.List;

@Controller
public class TrajectoryController {
    @Resource
    private TrajectoryMapper trajectoryMapper;

    @Resource
    private ElderMapper elderMapper;

    @RequestMapping("/getTrajectoryList")
    public String getTrajectoryList(Model model, String name, String type, String date) {
        List<Trajectory> list = trajectoryMapper.getTrajectoryList(name, type, date);
        List<Elder> elderList = elderMapper.getElderList();
        long total = list.size();
        long activeElders = list.stream().map(Trajectory::getT_name).distinct().count();
        long abnormal = list.stream().filter(t -> "告警".equals(t.getT_status()) || "异常".equals(t.getT_status())).count();
        model.addAttribute("trajectoryList", list);
        model.addAttribute("total", total);
        model.addAttribute("activeElders", activeElders);
        model.addAttribute("abnormal", abnormal);
        model.addAttribute("elderList", elderList);
        model.addAttribute("name", name);
        model.addAttribute("type", type);
        model.addAttribute("date", date);
        return "pages/trajectory-info";
    }

    @RequestMapping("/getElderTrajectory")
    @ResponseBody
    public List<Trajectory> getElderTrajectory(String t_name, String date) {
        return trajectoryMapper.getElderTrajectory(t_name, date);
    }

    @RequestMapping("/addTrajectory")
    public String addTrajectory(Trajectory trajectory) {
        trajectoryMapper.addTrajectory(trajectory);
        return "redirect:/getTrajectoryList";
    }

    @RequestMapping("/deleteTrajectory")
    public String deleteTrajectory(int t_id) {
        trajectoryMapper.deleteTrajectoryById(t_id);
        return "redirect:/getTrajectoryList";
    }
}
