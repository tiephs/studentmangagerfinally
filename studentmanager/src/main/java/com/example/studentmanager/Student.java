package com.example.studentmanager;

// Giữ nguyên dòng package của bạn ở đây nhé

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students") // Tên bảng phải khớp y hệt trong SQL Server
public class Student {

    @Id
    private int id;
    
    private String name;
    private int age;
    private String email; // Trường email mới thêm
    private String gender;


    // 1. Constructor mặc định (JPA bắt buộc phải có cái này)
    public Student() {
    }

    // 2. Constructor đầy đủ tham số
    public Student(int id, String name, int age, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
    }

    // 3. Các hàm Getter và Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}