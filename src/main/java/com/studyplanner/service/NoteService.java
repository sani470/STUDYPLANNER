package com.studyplanner.service;

import com.studyplanner.model.Note;
import com.studyplanner.model.User;
import com.studyplanner.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    public Note saveNote(Note note) {
        note.setUpdatedAt(LocalDateTime.now());
        return noteRepository.save(note);
    }

    public List<Note> getUserNotes(User user) {
        return noteRepository.findByUserOrderByPinnedDescCreatedAtDesc(user);
    }

    public Note getNoteById(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));
    }

    public void togglePin(Long id) {
        Note note = getNoteById(id);
        note.setPinned(!note.isPinned());
        noteRepository.save(note);
    }

    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }

    public long getNoteCount(User user) {
        return noteRepository.countByUser(user);
    }
}