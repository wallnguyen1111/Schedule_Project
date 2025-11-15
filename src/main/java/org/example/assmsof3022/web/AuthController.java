package org.example.assmsof3022.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "redirect", required = false) String redirect, Model model) {
        model.addAttribute("redirect", redirect);
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String studentId,
                              @RequestParam String password,
                              @RequestParam(value = "redirect", required = false) String redirect,
                              HttpServletRequest request,
                              Model model) {
        if ("sv001".equals(studentId) && "pass123".equals(password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("student", studentId);
            if (redirect != null && !redirect.isBlank()) {
                return "redirect:" + redirect;
            }
            return "redirect:/calendar#/calendar";
        } else {
            model.addAttribute("error", "sai thông tin đăng nhập");
            model.addAttribute("redirect", redirect);
            return "login";
        }
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession s = request.getSession(false);
        if (s != null) s.invalidate();
        return "redirect:/login";
    }
}