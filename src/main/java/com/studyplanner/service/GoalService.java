package com.studyplanner.service;

import com.studyplanner.model.StudyGoal;
import com.studyplanner.model.User;
import com.studyplanner.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GoalService {

    @Autowired
    private GoalRepository goalRepository;

    public StudyGoal saveGoal(StudyGoal goal) {
        if (goal.getTargetHours() > 0) {
            int percentage = (goal.getCompletedHours() * 100) / goal.getTargetHours();
            goal.setProgressPercentage(Math.min(percentage, 100));
        }
        if (goal.getProgressPercentage() >= 100) {
            goal.setStatus("COMPLETED");
        }
        return goalRepository.save(goal);
    }

    public List<StudyGoal> getActiveGoals(User user) {
        return goalRepository.findByUserAndStatus(user, "ACTIVE");
    }

    public List<StudyGoal> getAllGoals(User user) {
        return goalRepository.findByUserOrderByCreatedAtDesc(user);
    }

    public StudyGoal getGoalById(Long id) {
        return goalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Goal not found"));
    }

    public void updateProgress(Long id, int hoursToAdd) {
        StudyGoal goal = getGoalById(id);
        goal.setCompletedHours(goal.getCompletedHours() + hoursToAdd);
        saveGoal(goal);
    }

    public void deleteGoal(Long id) {
        goalRepository.deleteById(id);
    }

    public long getActiveGoalCount(User user) {
        return goalRepository.countByUserAndStatus(user, "ACTIVE");
    }

    public long getCompletedGoalCount(User user) {
        return goalRepository.countByUserAndStatus(user, "COMPLETED");
    }
}