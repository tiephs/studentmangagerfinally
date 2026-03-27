package com.example.studentmanager;

// Nhớ giữ nguyên dòng package của bạn ở đây nhé

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {
    
    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public String listStudents(Model model, @RequestParam(name = "keyword", required = false) String keyword) {
        // Gọi hàm search thay vì hàm getAll
        List<Student> students = studentService.searchStudents(keyword);
        
        model.addAttribute("students", students);
        model.addAttribute("keyword", keyword); // Nhớ lại từ khóa để điền lại vào ô input
        return "students";
    }
    // Khi người dùng gõ /students/1, /students/2...
    @GetMapping("/students/{id}")
    public String studentDetail(@PathVariable int id, Model model) {
        // Nhờ Service đi tìm bạn sinh viên có mã ID đó
        Student student = studentService.getStudentById(id);
        
        // Gửi dữ liệu bạn sinh viên đó sang giao diện
        model.addAttribute("student", student);
        
        // Trả về file giao diện tên là student-detail.html
        return "student-detail";
    }
    // 1. Mở trang Form điền thông tin
    @GetMapping("/students/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student()); // Gửi một object rỗng sang form để chứa dữ liệu
        return "student-add";
    }

    // 2. Nhận dữ liệu từ Form và lưu vào Database
    @PostMapping("/students/add")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.saveStudent(student);
        return "redirect:/students"; // Lưu xong thì tự động quay về trang danh sách
    }
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        // Gọi Service để xóa
        studentService.deleteStudent(id);
        
        // Xóa xong thì quay lại trang danh sách
        return "redirect:/students";
    }
    @GetMapping("/students/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        return "student-edit";
    }

    // 2. Hứng dữ liệu mới từ Form và lưu đè vào Database
    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable int id, @ModelAttribute("student") Student student) {
        // ID đã có sẵn trong object student, hàm save sẽ tự hiểu là lệnh Cập nhật
        studentService.saveStudent(student);
        return "redirect:/students";
    }
}