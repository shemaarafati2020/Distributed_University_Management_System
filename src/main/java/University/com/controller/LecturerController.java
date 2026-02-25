package University.com.controller;

import University.com.model.Lecturer;
import University.com.service.DepartmentService;
import University.com.service.LecturerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/lecturers")
public class LecturerController {

    private final LecturerService lecturerService;
    private final DepartmentService departmentService;

    @Autowired
    public LecturerController(LecturerService lecturerService, DepartmentService departmentService) {
        this.lecturerService = lecturerService;
        this.departmentService = departmentService;
    }

    @GetMapping
    public String listLecturers(Model model) {
        model.addAttribute("lecturers", lecturerService.findAll());
        return "lecturers/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("lecturer", new Lecturer());
        model.addAttribute("departments", departmentService.findAll());
        return "lecturers/form";
    }

    @PostMapping("/save")
    public String saveLecturer(@Valid @ModelAttribute("lecturer") Lecturer lecturer,
                               BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.findAll());
            return "lecturers/form";
        }
        lecturerService.save(lecturer);
        redirectAttributes.addFlashAttribute("successMessage", "Lecturer saved successfully!");
        return "redirect:/lecturers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return lecturerService.findById(id)
                .map(lecturer -> {
                    model.addAttribute("lecturer", lecturer);
                    model.addAttribute("departments", departmentService.findAll());
                    return "lecturers/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Lecturer not found!");
                    return "redirect:/lecturers";
                });
    }

    @GetMapping("/delete/{id}")
    public String deleteLecturer(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        lecturerService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Lecturer deleted successfully!");
        return "redirect:/lecturers";
    }
}

