package com.studyplanner.service;

import com.studyplanner.model.StudySession;
import com.studyplanner.model.User;
import com.studyplanner.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class SessionService {

    @Autowired
    private SessionRepository sessionRepository;

    public StudySession saveSession(StudySession session) {
        return sessionRepository.save(session);
    }

    public List<StudySession> getUserSessions(User user) {
        return sessionRepository.findByUserOrderByStartTimeDesc(user);
    }

    public int getTotalStudyHours(User user) {
        return sessionRepository.getTotalStudyMinutes(user) / 60;
    }

    public int getTodayStudyMinutes(User user) {
        LocalDateTime todayStart = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        return sessionRepository.getStudyMinutesSince(user, todayStart);
    }

    public int getWeekStudyMinutes(User user) {
        LocalDateTime weekStart = LocalDateTime.now().minusDays(7);
        return sessionRepository.getStudyMinutesSince(user, weekStart);
    }

    public int getTotalPomodoros(User user) {
        return sessionRepository.getTotalPomodoroCount(user);
    }

    public Map<String, Integer> getWeeklyChartData(User user) {
        LocalDateTime weekStart = LocalDateTime.now().minusDays(7);
        List<Object[]> data = sessionRepository.getWeeklyStudyData(user, weekStart);

        Map<String, Integer> chartData = new LinkedHashMap<>();
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        for (String day : days) {
            chartData.put(day, 0);
        }

        for (Object[] row : data) {
            chartData.put((String) row[0], ((Number) row[1]).intValue());
        }

        return chartData;
    }
}