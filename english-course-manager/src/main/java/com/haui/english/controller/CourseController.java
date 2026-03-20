package com.haui.english.controller;

import com.haui.english.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping("/")
    public String home(Model model) {
        // Lấy toàn bộ khóa học từ Database H2 ra
        model.addAttribute("courses", courseRepository.findAll());
        return "index";
    }
}