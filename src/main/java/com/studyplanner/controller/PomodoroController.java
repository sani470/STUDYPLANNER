package com.studyplanner.controller;

import com.studyplanner.model.*;
import com.studyplanner.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/pomodoro")
public class PomodoroController {

    @Autowired private SessionService sessionService;
    @Autowired private SubjectService subjectService;
    @Autowired private UserService userService;

    @GetMapping
    public String pomodoroPage(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName());
        model.addAttribute("subjects", subjectService.getUserSubjects(user));
        model.addAttribute("totalPomodoros", sessionService.getTotalPomodoros(user));
        model.addAttribute("todayMinutes", sessionService.getTodayStudyMinutes(user));
        return "pomodoro";
    }

    @PostMapping("/save-session")
    @ResponseBody
    public String saveSession(@RequestParam int duration,
                              @RequestParam int pomodoroCount,
                              @RequestParam(required = false) Long subjectId,
                              @RequestParam(required = false) String notes,
                              Authentication auth) {
        User user = userService.findByEmail(auth.getName());

        StudySession session = new StudySession();
        session.setUser(user);
        session.setDurationMinutes(duration);
        session.setPomodoroCount(pomodoroCount);
        session.setSessionType("POMODORO");
        session.setStartTime(LocalDateTime.now().minusMinutes(duration));
        session.setEndTime(LocalDateTime.now());
        session.setNotes(notes);

        if (subjectId != null) {
            session.setSubject(subjectService.getSubjectById(subjectId));
        }

        sessionService.saveSession(session);
        return "Session saved!";
    }
}