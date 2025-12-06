package com.example.isitcom.demo.controleur;

import com.example.isitcom.demo.entities.Produit;
import com.example.isitcom.demo.service.IserviceCategorie;
import com.example.isitcom.demo.service.Iserviceproduit;
import com.example.isitcom.demo.service.servicec;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@AllArgsConstructor
public class ContrelleurProduit {

    private final Iserviceproduit service;
    private  final IserviceCategorie  serviceCategorie;


    // Lister tous les produits
    @GetMapping("/all")
    public String getAllProduits(Model model){
        List<Produit> liste = service.getAllProduits();
        model.addAttribute("data", liste);
        return "accueil";
    }
    @GetMapping("/search")
    public String searchProduit(Model model, @RequestParam("mc") String mc) {
        List<Produit> liste = service.getAllProduitByMC(mc);
        model.addAttribute("data", liste);
        model.addAttribute("mc", mc);
        return "accueil";
    }


    @GetMapping("/new")
    public String addProduitForm(Model model){
        model.addAttribute("produit", new Produit());
        model.addAttribute("categorie", serviceCategorie.getAllCategories());
        return "add-produit";
    }


    @PostMapping("/save")
    public String saveProduit(@ModelAttribute Produit produit){
        service.saveProduit(produit);
        return "redirect:/all";
    }


    @GetMapping("/edit/{id}")
    public String editProduit(Model model, @PathVariable Long id){
        Produit p = service.getProduit(id);
        model.addAttribute("produit", p);
        model.addAttribute("categorie", serviceCategorie.getAllCategories());
        return "editProduit";
    }


    @PostMapping("/up")
    public String updateProduit(@ModelAttribute Produit prod){
        service.saveProduit(prod);
        return "redirect:/all";
    }


    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable("id") Long id){
        service.supprimerProduit(id);
        return "redirect:/all";
    }
}
