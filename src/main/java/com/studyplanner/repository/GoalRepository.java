// GoalRepository.java
package com.studyplanner.repository;

import com.studyplanner.model.StudyGoal;
import com.studyplanner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoalRepository extends JpaRepository<StudyGoal, Long> {
    List<StudyGoal> findByUserAndStatus(User user, String status);
    List<StudyGoal> findByUserOrderByCreatedAtDesc(User user);
    long countByUserAndStatus(User user, String status);
}