package com.example.controllers;

import com.example.entities.Bien;
import com.example.services.BienService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/biens")
public class BienController {

    @Autowired
    private BienService bienService;

    @GetMapping
    public String listeBiens(@RequestParam(required = false) String ville,
                             @RequestParam(required = false) String type,
                             @RequestParam(required = false) Boolean disponible,
                             Model model) {
        model.addAttribute("biens", bienService.filtrer(ville, type, disponible));
        model.addAttribute("ville", ville);
        model.addAttribute("type", type);
        model.addAttribute("disponible", disponible);
        return "bien/list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("bien", new Bien());
        return "bien/form";
    }

    @PostMapping("/save")
    public String saveBien(@ModelAttribute Bien bien) {
        bienService.save(bien);
        return "redirect:/biens";
    }

    @GetMapping("/edit/{id}")
    public String editBien(@PathVariable Long id, Model model) {
        model.addAttribute("bien", bienService.getById(id));
        return "bien/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBien(@PathVariable Long id) {
        bienService.delete(id);
        return "redirect:/biens";
    }
}