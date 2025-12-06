package com.example.isitcom.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class categorie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long iDcategories;
    private String nomCategorie;
    @OneToMany(mappedBy = "Categorie", cascade = CascadeType.ALL)//si je supprime catégorie les produits yetnaha
    @JsonIgnore
    List<Produit> produits;
}
