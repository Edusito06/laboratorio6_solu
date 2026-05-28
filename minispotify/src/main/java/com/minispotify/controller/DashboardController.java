package com.minispotify.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Authentication authentication, Model model) {
        String rol = "";
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            rol = authority.getAuthority();
            break;
        }

        boolean isAdmin = rol.equals("ROLE_ADMIN");

        model.addAttribute("username", authentication.getName());
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("rol", isAdmin ? "ADMIN" : "USER");
        return "dashboard";
    }
}
