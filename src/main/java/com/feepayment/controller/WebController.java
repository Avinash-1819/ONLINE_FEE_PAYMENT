package com.feepayment.controller;

import com.feepayment.model.FeeStructure;
import com.feepayment.repository.FeeStructureRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;
import java.util.List;




@Controller
public class WebController {

    private final FeeStructureRepository feeStructureRepository;

    public WebController(FeeStructureRepository feeStructureRepository) {
        this.feeStructureRepository = feeStructureRepository;
    }
    
    @GetMapping("/")

    public String home() {
        return "dashboard";
    }

    @GetMapping({"/dashboard", "/"})
    public String dashboard() {
        return "dashboard";
    }

    
    @GetMapping("/student")

    public String studentPortal(HttpSession session) {
        session.setAttribute("userRole", "student");
        return "redirect:/student/fees";
    }
    
    @GetMapping("/admin")
    public String adminPortal(HttpSession session) {
        session.setAttribute("userRole", "admin");
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping({"/student/fees", "/student"})
    public String studentFees(HttpSession session, Model model) {
        session.setAttribute("userRole", "student");
        model.addAttribute("user", "Student");
        return "student/fees";
    }
    
    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        session.setAttribute("userRole", "admin");
        model.addAttribute("user", "Admin");
        return "admin/dashboard";
    }
    
    @GetMapping("/admin/fees")
    public String adminFees(HttpSession session, Model model) {
        session.setAttribute("userRole", "admin");
        model.addAttribute("user", "Admin");

        List<FeeStructure> fees = feeStructureRepository.findAll();
        double totalAmount = fees.stream().map(FeeStructure::getAmount).filter(a -> a != null).mapToDouble(Double::doubleValue).sum();

        model.addAttribute("fees", fees);
        model.addAttribute("totalCategories", fees.size());
        model.addAttribute("totalAmount", totalAmount);

        // Student-related stats are not yet fully wired in the Mongo version.
        model.addAttribute("totalStudents", 0);
        model.addAttribute("collectionRate", "0%");

        return "admin/fees";
    }


    
    @GetMapping("/admin/reports")
    public String adminReports(HttpSession session, Model model) {
        session.setAttribute("userRole", "admin");
        model.addAttribute("user", "Admin");
        return "admin/reports";
    }
}