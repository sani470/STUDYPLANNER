// NoteRepository.java
package com.studyplanner.repository;

import com.studyplanner.model.Note;
import com.studyplanner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByUserOrderByPinnedDescCreatedAtDesc(User user);
    List<Note> findByUserAndSubjectId(User user, Long subjectId);
    long countByUser(User user);
}