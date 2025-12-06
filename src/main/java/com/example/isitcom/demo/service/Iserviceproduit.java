package com.example.isitcom.demo.service;

import com.example.isitcom.demo.entities.Produit;

import java.util.List;

public interface Iserviceproduit {
    public void  saveProduit(Produit produit);
    public void  supprimerProduit(Long id);

    public Produit getProduit(Long id);
    public List<Produit> getAllProduits();
    public List<Produit> getAllProduitByMC (String mc);
}
