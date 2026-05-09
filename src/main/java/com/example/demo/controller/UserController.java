package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

@Controller
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // Halaman Utama
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("users", service.getAll());
        if (!model.containsAttribute("user")) {
            model.addAttribute("user", new User());
        }
        return "index";
    }

    // Simpan Baru atau Update Data
    @PostMapping("/save")
    public String save(@ModelAttribute("user") User user) {
        service.save(user);
        return "redirect:/";
    }

    // Mengambil data untuk proses Edit
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        User user = service.getById(id);
        if (user != null) {
            model.addAttribute("user", user);
            model.addAttribute("users", service.getAll());
            return "index";
        }
        return "redirect:/";
    }

    // Menghapus Data
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}