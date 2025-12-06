package com.example.isitcom.demo.repository;

import com.example.isitcom.demo.entities.Produit;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ProduitRepository extends JpaRepository<Produit,Long> {
    //List<Produit> findByNomContains(String mc);
    @Query("select p from Produit p where p.nom like:x")
    public List<Produit> rechercherParMotcle(@Param("x")String mc);
}
