package com.xszx.controller;

import com.xszx.beans.Medication;
import com.xszx.mapper.MedicationMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Controller
public class MedicationController {
    @Resource
    private MedicationMapper medicationMapper;

    @RequestMapping("/getMedicationList")
    public String getMedicationList(Model model) {
        return buildMedicationModel(model, medicationMapper.getMedicationList(), null, null);
    }

    @RequestMapping("/to_addMedication")
    public String to_addMedication(Model model) {
        return "pages/medication-add";
    }

    @RequestMapping("/addMedication")
    public String addMedication(Medication medication) {
        medication.setM_sta("待服用");
        medicationMapper.addMedication(medication);
        return "redirect:/getMedicationList";
    }

    @RequestMapping("/markMedication")
    public String markMedication(String name, String status) {
        medicationMapper.updateStatus(name, status);
        return "redirect:/getMedicationList";
    }

    @RequestMapping("/searchMedication")
    public String searchMedication(Model model, String keyword, String status) {
        return buildMedicationModel(model, medicationMapper.searchMedication(keyword, status), keyword, status);
    }

    private String buildMedicationModel(Model model, List<Medication> list, String keyword, String status) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM-dd HH:mm");
        Map<String, String> timeMap = new HashMap<>();
        for (Medication m : list) {
            if (m.getM_time() != null) timeMap.put(m.getM_name(), sdf.format(m.getM_time()));
        }
        model.addAttribute("medicationList", list);
        model.addAttribute("timeMap", timeMap);
        model.addAttribute("totalToday", list.size());
        model.addAttribute("taken", list.stream().filter(m -> "已服用".equals(m.getM_sta())).count());
        model.addAttribute("pending", list.stream().filter(m -> "待服用".equals(m.getM_sta())).count());
        model.addAttribute("missed", list.stream().filter(m -> "已错过".equals(m.getM_sta())).count());
        model.addAttribute("elderCount", list.stream().map(Medication::getM_aid_name).distinct().count());
        model.addAttribute("totalCount", list.size());
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        return "pages/medication-info";
    }
}
