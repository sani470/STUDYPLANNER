package com.studyplanner.controller;

import com.studyplanner.model.*;
import com.studyplanner.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/goals")
public class GoalController {

    @Autowired private GoalService goalService;
    @Autowired private SubjectService subjectService;
    @Autowired private UserService userService;

    @GetMapping
    public String showGoals(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName());
        model.addAttribute("goals", goalService.getAllGoals(user));
        model.addAttribute("subjects", subjectService.getUserSubjects(user));
        model.addAttribute("newGoal", new StudyGoal());
        return "goals";
    }

    @PostMapping("/add")
    public String addGoal(@ModelAttribute StudyGoal goal,
                          @RequestParam(required = false) Long subjectId,
                          Authentication auth) {
        User user = userService.findByEmail(auth.getName());
        goal.setUser(user);
        goal.setStatus("ACTIVE");
        goal.setCompletedHours(0);
        if (subjectId != null) {
            goal.setSubject(subjectService.getSubjectById(subjectId));
        }
        goalService.saveGoal(goal);
        return "redirect:/goals";
    }

    @PostMapping("/update-progress/{id}")
    public String updateProgress(@PathVariable Long id, @RequestParam int hours) {
        goalService.updateProgress(id, hours);
        return "redirect:/goals";
    }

    @GetMapping("/delete/{id}")
    public String deleteGoal(@PathVariable Long id) {
        goalService.deleteGoal(id);
        return "redirect:/goals";
    }
}