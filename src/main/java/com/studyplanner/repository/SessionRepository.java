// SessionRepository.java
package com.studyplanner.repository;

import com.studyplanner.model.StudySession;
import com.studyplanner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SessionRepository extends JpaRepository<StudySession, Long> {
    List<StudySession> findByUserOrderByStartTimeDesc(User user);

    @Query("SELECT COALESCE(SUM(s.durationMinutes), 0) FROM StudySession s WHERE s.user = ?1")
    int getTotalStudyMinutes(User user);

    @Query("SELECT COALESCE(SUM(s.durationMinutes), 0) FROM StudySession s WHERE s.user = ?1 AND s.startTime >= ?2")
    int getStudyMinutesSince(User user, LocalDateTime since);

    @Query("SELECT COALESCE(SUM(s.pomodoroCount), 0) FROM StudySession s WHERE s.user = ?1")
    int getTotalPomodoroCount(User user);

    // For weekly chart data
    @Query("SELECT FUNCTION('DAYNAME', s.startTime), COALESCE(SUM(s.durationMinutes), 0) " +
            "FROM StudySession s WHERE s.user = ?1 AND s.startTime >= ?2 GROUP BY FUNCTION('DAYNAME', s.startTime)")
    List<Object[]> getWeeklyStudyData(User user, LocalDateTime weekStart);
}