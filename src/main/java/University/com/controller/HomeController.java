package University.com.controller;

import University.com.model.Student;
import University.com.service.CourseService;
import University.com.service.DepartmentService;
import University.com.service.LecturerService;
import University.com.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
public class HomeController {

    private final DepartmentService departmentService;
    private final StudentService studentService;
    private final LecturerService lecturerService;
    private final CourseService courseService;

    @Autowired
    public HomeController(DepartmentService departmentService, StudentService studentService,
                          LecturerService lecturerService, CourseService courseService) {
        this.departmentService = departmentService;
        this.studentService = studentService;
        this.lecturerService = lecturerService;
        this.courseService = courseService;
    }

    @GetMapping("/")
    public String home(Model model) {
        var students = studentService.findAll();
        model.addAttribute("departmentCount", departmentService.findAll().size());
        model.addAttribute("studentCount", students.size());
        model.addAttribute("lecturerCount", lecturerService.findAll().size());
        model.addAttribute("courseCount", courseService.findAll().size());
        // Show up to 6 most recent students on the dashboard
        List<Student> recentStudents = new ArrayList<>(students);
        Collections.reverse(recentStudents);
        if (recentStudents.size() > 6) {
            recentStudents = recentStudents.subList(0, 6);
        }
        model.addAttribute("recentStudents", recentStudents);
        return "index";
    }
}

