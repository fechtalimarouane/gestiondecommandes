package com.gestiondecommandes.dto;

import java.math.BigDecimal;

public record ProduitResponse (Long id, String nom, String description, BigDecimal prix, Integer stock) {
}
