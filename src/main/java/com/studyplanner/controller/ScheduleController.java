package com.studyplanner.controller;

import com.studyplanner.model.*;
import com.studyplanner.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/schedule")
public class ScheduleController {

    @Autowired private ScheduleService scheduleService;
    @Autowired private SubjectService subjectService;
    @Autowired private UserService userService;

    @GetMapping
    public String showSchedule(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName());
        model.addAttribute("schedules", scheduleService.getAllSchedules(user));
        model.addAttribute("todaySchedules", scheduleService.getTodaySchedules(user));
        model.addAttribute("subjects", subjectService.getUserSubjects(user));
        model.addAttribute("newSchedule", new StudySchedule());
        return "schedule";
    }

    @PostMapping("/add")
    public String addSchedule(@ModelAttribute StudySchedule schedule,
                              @RequestParam Long subjectId,
                              Authentication auth) {
        User user = userService.findByEmail(auth.getName());
        Subject subject = subjectService.getSubjectById(subjectId);
        schedule.setUser(user);
        schedule.setSubject(subject);
        schedule.setStatus("PENDING");
        schedule.setDayOfWeek(schedule.getStudyDate().getDayOfWeek().toString());
        scheduleService.saveSchedule(schedule);
        return "redirect:/schedule";
    }

    @GetMapping("/complete/{id}")
    public String completeSchedule(@PathVariable Long id) {
        scheduleService.updateStatus(id, "COMPLETED");
        return "redirect:/schedule";
    }

    @GetMapping("/delete/{id}")
    public String deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
        return "redirect:/schedule";
    }
}