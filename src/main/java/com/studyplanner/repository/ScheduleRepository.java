// ScheduleRepository.java
package com.studyplanner.repository;

import com.studyplanner.model.StudySchedule;
import com.studyplanner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<StudySchedule, Long> {
    List<StudySchedule> findByUserAndStudyDateOrderByStartTimeAsc(User user, LocalDate date);
    List<StudySchedule> findByUserOrderByStudyDateAscStartTimeAsc(User user);
    List<StudySchedule> findByUserAndStudyDateBetween(User user, LocalDate start, LocalDate end);

    @Query("SELECT s FROM StudySchedule s WHERE s.user = ?1 AND s.status = 'PENDING' AND s.studyDate = ?2")
    List<StudySchedule> findTodayPendingSchedules(User user, LocalDate today);

    long countByUserAndStatus(User user, String status);
}