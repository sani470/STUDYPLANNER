package com.studyplanner.service;

import com.studyplanner.model.StudySchedule;
import com.studyplanner.model.User;
import com.studyplanner.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    public StudySchedule saveSchedule(StudySchedule schedule) {
        return scheduleRepository.save(schedule);
    }

    public List<StudySchedule> getTodaySchedules(User user) {
        return scheduleRepository.findByUserAndStudyDateOrderByStartTimeAsc(user, LocalDate.now());
    }

    public List<StudySchedule> getAllSchedules(User user) {
        return scheduleRepository.findByUserOrderByStudyDateAscStartTimeAsc(user);
    }

    public List<StudySchedule> getSchedulesBetween(User user, LocalDate start, LocalDate end) {
        return scheduleRepository.findByUserAndStudyDateBetween(user, start, end);
    }

    public StudySchedule getScheduleById(Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));
    }

    public void updateStatus(Long id, String status) {
        StudySchedule schedule = getScheduleById(id);
        schedule.setStatus(status);
        scheduleRepository.save(schedule);
    }

    public void deleteSchedule(Long id) {
        scheduleRepository.deleteById(id);
    }

    public long getCompletedCount(User user) {
        return scheduleRepository.countByUserAndStatus(user, "COMPLETED");
    }
}