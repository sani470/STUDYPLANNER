package com.studyplanner.controller;

import com.studyplanner.model.Subject;
import com.studyplanner.model.User;
import com.studyplanner.service.SubjectService;
import com.studyplanner.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired private SubjectService subjectService;
    @Autowired private UserService userService;

    @GetMapping
    public String listSubjects(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName());
        model.addAttribute("subjects", subjectService.getUserSubjects(user));
        model.addAttribute("newSubject", new Subject());
        return "subjects";
    }

    @PostMapping("/add")
    public String addSubject(@ModelAttribute Subject subject, Authentication auth) {
        User user = userService.findByEmail(auth.getName());
        subject.setUser(user);
        subjectService.saveSubject(subject);
        return "redirect:/subjects";
    }

    @PostMapping("/edit/{id}")
    public String editSubject(@PathVariable Long id, @ModelAttribute Subject subject, Authentication auth) {
        Subject existing = subjectService.getSubjectById(id);
        existing.setName(subject.getName());
        existing.setDescription(subject.getDescription());
        existing.setColor(subject.getColor());
        existing.setPriority(subject.getPriority());
        existing.setTotalHoursPlanned(subject.getTotalHoursPlanned());
        subjectService.saveSubject(existing);
        return "redirect:/subjects";
    }

    @GetMapping("/delete/{id}")
    public String deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
        return "redirect:/subjects";
    }
}