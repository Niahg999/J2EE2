package com.example.Tuan03.Controller;

import com.example.Tuan03.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    @GetMapping("/home")
    public String index() {
        return "index"; // trả về index.html trong templates
    }

    @GetMapping("/demo")
    public String demoPage(Model model) {
        Student student = new Student(1, "Nguyễn Văn A");
        model.addAttribute("student", student);
        model.addAttribute("message", "Welcome Thymeleaf!");
        return "demo";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
