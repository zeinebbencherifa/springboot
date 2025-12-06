package com.example.isitcom.demo.APIREST;

import com.example.isitcom.demo.entities.Produit;
import com.example.isitcom.demo.service.Iserviceproduit;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//pour consommer les api avec angular
@CrossOrigin("*")
@AllArgsConstructor
@RequestMapping("/api")
public class ProduitRestControler {
    private Iserviceproduit service;
    @GetMapping("/all")
    public List<Produit> getAllProduits(){
        return service.getAllProduits();
    }
    @GetMapping(path = "/produit")
    public List<Produit> getProduitsbymc(@RequestParam(required = false,defaultValue = "") String mc){
        return service.getAllProduitByMC(mc);
    }
    @GetMapping("/product/{id}")
    public Produit getProduitById(@PathVariable long id){
        return this.service.getProduit(id);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteProduitById(@PathVariable long id){
        service.supprimerProduit(id);
    }
    @PostMapping("/add")
    public Produit addProduit(@RequestBody Produit p){
        service.saveProduit(p);
        return p;

    }
    @PutMapping("/update")
    public   Produit updateProduit(@RequestBody Produit p){
        service.saveProduit(p);
        return p;

    }
}
