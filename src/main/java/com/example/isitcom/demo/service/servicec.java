package com.example.isitcom.demo.service;

import com.example.isitcom.demo.entities.categorie;
import com.example.isitcom.demo.repository.CategorieRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor

public class servicec implements IserviceCategorie {
    @Autowired
        private CategorieRepository categorieRepository;

        @Override
        public List<categorie> getAllCategories() {
            return categorieRepository.findAll();
        }
    }



