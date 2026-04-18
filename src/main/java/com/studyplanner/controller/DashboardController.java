package com.studyplanner.controller;

import com.studyplanner.model.User;
import com.studyplanner.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.Map;

@Controller
public class DashboardController {

    @Autowired private UserService userService;
    @Autowired private SubjectService subjectService;
    @Autowired private ScheduleService scheduleService;
    @Autowired private GoalService goalService;
    @Autowired private SessionService sessionService;
    @Autowired private NoteService noteService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName());

        // Stats
        model.addAttribute("userName", user.getFullName());
        model.addAttribute("totalSubjects", subjectService.getSubjectCount(user));
        model.addAttribute("totalStudyHours", sessionService.getTotalStudyHours(user));
        model.addAttribute("todayMinutes", sessionService.getTodayStudyMinutes(user));
        model.addAttribute("weekMinutes", sessionService.getWeekStudyMinutes(user));
        model.addAttribute("activeGoals", goalService.getActiveGoalCount(user));
        model.addAttribute("completedGoals", goalService.getCompletedGoalCount(user));
        model.addAttribute("totalPomodoros", sessionService.getTotalPomodoros(user));
        model.addAttribute("completedSchedules", scheduleService.getCompletedCount(user));
        model.addAttribute("totalNotes", noteService.getNoteCount(user));

        // Today's schedule
        model.addAttribute("todaySchedules", scheduleService.getTodaySchedules(user));

        // Active goals
        model.addAttribute("goals", goalService.getActiveGoals(user));

        // Subjects
        model.addAttribute("subjects", subjectService.getUserSubjects(user));

        return "dashboard";
    }

    @GetMapping("/api/chart-data")
    @ResponseBody
    public Map<String, Integer> getChartData(Authentication auth) {
        User user = userService.findByEmail(auth.getName());
        return sessionService.getWeeklyChartData(user);
    }
}