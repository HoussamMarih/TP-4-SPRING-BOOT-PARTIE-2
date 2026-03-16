package com.fstm.jpa.reposetories;

import com.fstm.jpa.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProduitsRepository extends JpaRepository<Produit,Integer> {


}
