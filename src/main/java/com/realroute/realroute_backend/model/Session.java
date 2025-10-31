package com.realroute.realroute_backend.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long mentorId;
    private Long menteeId;
    private String mentorName;
    private String menteeName;
    private LocalDateTime scheduledTime;
    private Integer durationMinutes;
    private String topic;
    private String status; // UPCOMING, COMPLETED, CANCELLED
    private String meetingLink;
    private String notes;
}
