package com.example.isitcom.demo.repository;

import com.example.isitcom.demo.entities.Produit;
import com.example.isitcom.demo.entities.categorie;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Controller;



public interface CategorieRepository extends JpaRepository<categorie,Long>  {
}
