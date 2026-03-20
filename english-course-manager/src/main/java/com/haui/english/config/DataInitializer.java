package com.haui.english.config;

import com.haui.english.model.Course;
import com.haui.english.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component // Dùng @Component để Spring Boot quét trúng 100%
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CourseRepository repository;

    @Override
    public void run(String... args) throws Exception {
        // Xóa sạch dữ liệu cũ (nếu có) và nạp mới
        repository.deleteAll();

        repository.save(new Course("Luyện thi IELTS 7.0+", "Mr. Jay", "3.500.000đ"));
        repository.save(new Course("Tiếng Anh Giao Tiếp", "Ms. Anna", "1.200.000đ"));
        repository.save(new Course("Ngữ pháp căn bản", "Thầy Tùng", "500.000đ"));

        System.out.println("-----------------------------------------");
        System.out.println(">> ĐÃ NẠP DỮ LIỆU THÀNH CÔNG");
        System.out.println("-----------------------------------------");
    }
}