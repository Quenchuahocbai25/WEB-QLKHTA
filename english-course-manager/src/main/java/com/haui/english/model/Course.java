package com.haui.english.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String instructor;
    private String price;

    public Course(String title, String instructor, String price) {
        this.title = title;
        this.instructor = instructor;
        this.price = price;
    }
}