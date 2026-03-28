package com.example.controllers;

import com.example.entities.Bail;
import com.example.services.BailService;
import com.example.services.BienService;
import com.example.services.LocataireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
@RequestMapping("/baux")
public class BailController {

    @Autowired
    private BailService bailService;

    @Autowired
    private BienService bienService;

    @Autowired
    private LocataireService locataireService;

    @GetMapping
    public String listeBaux(@RequestParam(required = false) String statut,
                            @RequestParam(required = false) LocalDate debut,
                            @RequestParam(required = false) LocalDate fin,
                            Model model) {
        model.addAttribute("baux", bailService.filtrer(statut, debut, fin));
        model.addAttribute("statut", statut);
        model.addAttribute("debut", debut);
        model.addAttribute("fin", fin);
        return "bail/list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("bail", new Bail());
        model.addAttribute("biens", bienService.getAll());
        model.addAttribute("locataires", locataireService.getAll());
        return "bail/form";
    }

    @PostMapping("/save")
    public String saveBail(@ModelAttribute Bail bail,
                           @RequestParam("bienId") Long bienId,
                           @RequestParam("locataireId") Long locataireId) {
        bail.setBien(bienService.getById(bienId));
        bail.setLocataire(locataireService.getById(locataireId));
        bailService.save(bail);
        return "redirect:/baux";
    }

    @GetMapping("/edit/{id}")
    public String editBail(@PathVariable Long id, Model model) {
        model.addAttribute("bail", bailService.getById(id));
        model.addAttribute("biens", bienService.getAll());
        model.addAttribute("locataires", locataireService.getAll());
        return "bail/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBail(@PathVariable Long id) {
        bailService.delete(id);
        return "redirect:/baux";
    }
}