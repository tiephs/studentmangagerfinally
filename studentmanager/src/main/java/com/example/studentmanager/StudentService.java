package com.example.studentmanager;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository; // <--- Biến này phải khớp tên với chữ ở dưới

    // Hàm lấy danh sách sinh viên (Của hôm qua)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Hàm tìm 1 sinh viên theo ID (Bạn vừa thêm)
    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }
    // Hàm tìm kiếm: Có từ khóa thì tìm, không có thì lấy tất cả
    // Hàm tìm kiếm siêu cấp: Tìm theo ID, Tên hoặc Email
    public List<Student> searchStudents(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            
            // 1. Thử kiểm tra xem người dùng có đang gõ mã số ID không (VD: gõ "1", "2")
            try {
                int id = Integer.parseInt(keyword);
                Student student = studentRepository.findById(id).orElse(null);
                if (student != null) {
                    return List.of(student); // Nếu đúng là ID thì trả về luôn bạn đó
                }
            } catch (NumberFormatException e) {
                // Nếu người dùng gõ chữ (VD: "Văn", "a@gmail") thì máy tự hiểu không phải ID và bỏ qua lỗi này
            }

            // 2. Nếu không phải ID, thì tiến hành quét tìm trong cột Tên và cột Email
            return studentRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword);
        }
        
        // Nếu ô tìm kiếm để trống thì hiển thị tất cả
        return studentRepository.findAll(); 
    }
    // Hàm lưu sinh viên mới vào Database
    public void saveStudent(Student student) {
        studentRepository.save(student);
    }
    // Hàm xóa sinh viên theo ID
    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }
}