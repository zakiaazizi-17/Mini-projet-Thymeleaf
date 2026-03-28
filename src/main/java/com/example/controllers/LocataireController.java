package com.example.controllers;

import com.example.entities.Locataire;
import com.example.services.LocataireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/locataires")
public class LocataireController {

    @Autowired
    private LocataireService locataireService;

    @GetMapping
    public String listeLocataires(Model model) {
        model.addAttribute("locataires", locataireService.getAll());
        return "locataire/list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("locataire", new Locataire());
        return "locataire/form";
    }

    @PostMapping("/save")
    public String saveLocataire(@ModelAttribute Locataire locataire) {
        locataireService.save(locataire);
        return "redirect:/locataires";
    }

    @GetMapping("/edit/{id}")
    public String editLocataire(@PathVariable Long id, Model model) {
        model.addAttribute("locataire", locataireService.getById(id));
        return "locataire/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteLocataire(@PathVariable Long id) {
        locataireService.delete(id);
        return "redirect:/locataires";
    }
}