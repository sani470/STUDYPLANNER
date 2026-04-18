package com.studyplanner.service;

import com.studyplanner.model.Subject;
import com.studyplanner.model.User;
import com.studyplanner.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    public Subject saveSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    public List<Subject> getUserSubjects(User user) {
        return subjectRepository.findByUserOrderByPriorityAsc(user);
    }

    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
    }

    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }

    public long getSubjectCount(User user) {
        return subjectRepository.countByUser(user);
    }
}