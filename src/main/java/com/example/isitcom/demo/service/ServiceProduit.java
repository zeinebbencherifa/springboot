package com.example.isitcom.demo.service;

import com.example.isitcom.demo.entities.Produit;
import com.example.isitcom.demo.repository.ProduitRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
public class ServiceProduit implements Iserviceproduit {
    //@Autowired

    private ProduitRepository produitRepository;
    @Override
    public void saveProduit(Produit produit) {
        produitRepository.save(produit);

    }

    @Override
    public void supprimerProduit(Long id) {
        produitRepository.deleteById(id);

    }



    @Override
    public Produit getProduit(Long id) {
         return produitRepository.findById(id).get();
    }

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    public List<Produit> getAllProduitByMC(String mc) {
        return produitRepository.rechercherParMotcle(mc);
    }
}
