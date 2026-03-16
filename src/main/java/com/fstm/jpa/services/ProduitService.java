package com.fstm.jpa.services;

import com.fstm.jpa.entities.Produit;
import com.fstm.jpa.reposetories.ProduitsRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProduitService {
    @Autowired
    private ProduitsRepository produitRepository;

    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    public Produit getProduitById(int id) {
        return produitRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Produit not found with id: " + id));
    }

    public Produit createProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    public Produit updateProduit(int id, Produit newProduit) {
        Produit produit = produitRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Produit not found with id: " + id));

        produit.setNom(newProduit.getNom());
        produit.setPrix(newProduit.getPrix());
        return produitRepository.save(produit);
    }
    public void deleteProduit(int id) {
        Produit produit = produitRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Produit not found with id: " + id));

        produitRepository.delete(produit);
    }

}
