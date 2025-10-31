package com.realroute.realroute_backend.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "mentors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mentor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String role;
    private String company;
    private String industry;
    private String avatar;
    private Double rating;
    private Integer reviewCount;
    private String expertise; // Comma-separated tags
    private String bio;
    private Integer sessionsCompleted;
}