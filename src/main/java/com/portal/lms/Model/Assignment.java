package com.portal.lms.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "assignments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Assignment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length=2000)
    private String description;

    @ManyToOne
    private Courses course;
}

