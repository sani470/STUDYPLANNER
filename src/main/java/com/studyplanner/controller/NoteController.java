package com.studyplanner.controller;

import com.studyplanner.model.*;
import com.studyplanner.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notes")
public class NoteController {

    @Autowired private NoteService noteService;
    @Autowired private SubjectService subjectService;
    @Autowired private UserService userService;

    @GetMapping
    public String showNotes(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName());
        model.addAttribute("notes", noteService.getUserNotes(user));
        model.addAttribute("subjects", subjectService.getUserSubjects(user));
        model.addAttribute("newNote", new Note());
        return "notes";
    }

    @PostMapping("/add")
    public String addNote(@ModelAttribute Note note,
                          @RequestParam(required = false) Long subjectId,
                          Authentication auth) {
        User user = userService.findByEmail(auth.getName());
        note.setUser(user);
        if (subjectId != null) {
            note.setSubject(subjectService.getSubjectById(subjectId));
        }
        noteService.saveNote(note);
        return "redirect:/notes";
    }

    @PostMapping("/edit/{id}")
    public String editNote(@PathVariable Long id, @ModelAttribute Note note) {
        Note existing = noteService.getNoteById(id);
        existing.setTitle(note.getTitle());
        existing.setContent(note.getContent());
        existing.setCategory(note.getCategory());
        noteService.saveNote(existing);
        return "redirect:/notes";
    }

    @GetMapping("/pin/{id}")
    public String pinNote(@PathVariable Long id) {
        noteService.togglePin(id);
        return "redirect:/notes";
    }

    @GetMapping("/delete/{id}")
    public String deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
        return "redirect:/notes";
    }
}