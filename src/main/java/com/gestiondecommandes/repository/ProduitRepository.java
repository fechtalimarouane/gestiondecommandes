package com.gestiondecommandes.repository;

import com.gestiondecommandes.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long>{
}
