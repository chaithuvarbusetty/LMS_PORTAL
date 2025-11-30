package com.portal.lms.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "submissions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Submission {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Assignment assignment;

    @ManyToOne
    private Users student;

    private String fileUrl;
    private Double grade;
    private String feedback;
}
