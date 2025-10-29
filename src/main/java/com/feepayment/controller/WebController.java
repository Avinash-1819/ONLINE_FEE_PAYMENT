package com.feepayment.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import javax.servlet.http.HttpSession;

@Controller
public class WebController {
    
    @GetMapping("/")
    public String home() {
        return "dashboard";
    }
    
    @GetMapping("/dashboard")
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
    
    @GetMapping("/student/fees")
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
        return "admin/fees";
    }
    
    @GetMapping("/admin/reports")
    public String adminReports(HttpSession session, Model model) {
        session.setAttribute("userRole", "admin");
        model.addAttribute("user", "Admin");
        return "admin/reports";
    }
}