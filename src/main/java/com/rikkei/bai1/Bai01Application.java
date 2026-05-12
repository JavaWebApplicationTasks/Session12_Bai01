package com.rikkei.bai1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Bai01Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai01Application.class, args);
    }

    @Bean
    public CommandLineRunner run() {
        return args -> {
            System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
        };
    }

}

// Phần 1: Phân tích về "Starter" trong Spring Boot
//1. Tại sao spring-boot-starter-web được gọi là một "Starter"?
//Trong Spring truyền thống, để dựng một ứng dụng Web, phải tự tìm kiếm và khai báo hàng chục thư viện khác nhau (Spring MVC, Jackson, Tomcat, Logging...). "Starter" đóng vai trò như một "combo được đóng gói sẵn".
//Thay vì tự chọn món lẻ, chỉ cần gọi "Combo Web", Spring Boot sẽ tự động kéo về tất cả các thư viện cần thiết để chạy một ứng dụng Web. Nó giúp đảm bảo các phiên bản của các thư viện này tương thích hoàn toàn với nhau.
//2. Nó giúp chúng ta không phải khai báo những thư viện nhỏ lẻ nào?
//Khi thêm spring-boot-starter-web, Spring Boot sẽ ngầm định thêm các thành phần sau (mà nếu làm thủ công sẽ rất mệt):
//Spring MVC: Thư viện cốt lõi để xây dựng RESTful hoặc ứng dụng Web (thay thế cho Servlet/JSP cấu hình tay).
//Embedded Tomcat: Server được nhúng trực tiếp vào file .jar. không cần cài Tomcat rời trên máy.
//Jackson: Thư viện tự động chuyển đổi dữ liệu qua lại giữa Java Object và JSON.
//Spring Boot Starter Logging (Logback/SLF4J): Hệ thống ghi log mặc định.
//Spring Boot Starter Validation: Hỗ trợ kiểm tra dữ liệu đầu vào.