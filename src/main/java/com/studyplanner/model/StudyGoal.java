package com.studyplanner.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "study_goals")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class StudyGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    private String goalType; // DAILY, WEEKLY, MONTHLY, CUSTOM

    private int targetHours;

    private int completedHours;

    private int progressPercentage;

    private LocalDate startDate;

    private LocalDate endDate;

    private String status; // ACTIVE, COMPLETED, EXPIRED

    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
}