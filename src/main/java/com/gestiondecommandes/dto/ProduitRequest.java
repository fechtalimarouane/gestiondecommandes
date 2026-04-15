package com.gestiondecommandes.dto;

import java.math.BigDecimal;

public record ProduitRequest(String nom, String description, BigDecimal prix, Integer stock) {
}




