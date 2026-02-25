package University.com.controller;

import University.com.model.Course;
import University.com.service.CourseService;
import University.com.service.DepartmentService;
import University.com.service.LecturerService;
import University.com.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    private final DepartmentService departmentService;
    private final LecturerService lecturerService;
    private final StudentService studentService;

    @Autowired
    public CourseController(CourseService courseService, DepartmentService departmentService,
                            LecturerService lecturerService, StudentService studentService) {
        this.courseService = courseService;
        this.departmentService = departmentService;
        this.lecturerService = lecturerService;
        this.studentService = studentService;
    }

    @GetMapping
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "courses/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("lecturers", lecturerService.findAll());
        model.addAttribute("students", studentService.findAll());
        return "courses/form";
    }

    @PostMapping("/save")
    public String saveCourse(@Valid @ModelAttribute("course") Course course,
                             BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.findAll());
            model.addAttribute("lecturers", lecturerService.findAll());
            model.addAttribute("students", studentService.findAll());
            return "courses/form";
        }
        courseService.save(course);
        redirectAttributes.addFlashAttribute("successMessage", "Course saved successfully!");
        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return courseService.findById(id)
                .map(course -> {
                    model.addAttribute("course", course);
                    model.addAttribute("departments", departmentService.findAll());
                    model.addAttribute("lecturers", lecturerService.findAll());
                    model.addAttribute("students", studentService.findAll());
                    return "courses/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Course not found!");
                    return "redirect:/courses";
                });
    }

    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        courseService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Course deleted successfully!");
        return "redirect:/courses";
    }

    @PostMapping("/{courseId}/enroll/{studentId}")
    public String enrollStudent(@PathVariable Long courseId, @PathVariable Long studentId,
                                RedirectAttributes redirectAttributes) {
        courseService.enrollStudent(courseId, studentId);
        redirectAttributes.addFlashAttribute("successMessage", "Student enrolled successfully!");
        return "redirect:/courses/edit/" + courseId;
    }

    @GetMapping("/{courseId}/remove/{studentId}")
    public String removeStudent(@PathVariable Long courseId, @PathVariable Long studentId,
                                RedirectAttributes redirectAttributes) {
        courseService.removeStudent(courseId, studentId);
        redirectAttributes.addFlashAttribute("successMessage", "Student removed from course!");
        return "redirect:/courses/edit/" + courseId;
    }
}

