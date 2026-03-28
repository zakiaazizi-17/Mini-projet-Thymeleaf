package com.example.controllers;

import com.example.services.BailService;
import com.example.services.BienService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDate;

@Controller
@RequestMapping("/stats")
public class StatController {

    @Autowired
    private BienService bienService;

    @Autowired
    private BailService bailService;

    @GetMapping
    public String statistiques(@RequestParam(required = false) Integer annee,
                               @RequestParam(required = false) Integer trimestre,
                               Model model) {
        int currentYear = LocalDate.now().getYear();
        int currentQuarter = (LocalDate.now().getMonthValue() - 1) / 3 + 1;

        annee = (annee != null) ? annee : currentYear;
        trimestre = (trimestre != null) ? trimestre : currentQuarter;

        model.addAttribute("tauxOccupation", bailService.getTauxOccupation());
        model.addAttribute("nbBiensTotaux", bienService.getAll().size());
        model.addAttribute("nbBiensDisponibles", bienService.countBiensDisponibles());
        model.addAttribute("nbBiensLoues", bienService.countBiensLoues());
        model.addAttribute("loyersTrimestre", bailService.getLoyersPerçusParTrimestre(annee, trimestre));
        model.addAttribute("annee", annee);
        model.addAttribute("trimestre", trimestre);

        return "stats/dashboard";
    }
}