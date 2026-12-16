package tn.esprit.autolocapi.dto;

import java.math.BigDecimal;

public record ChiffreAffairesAgenceDTO(Long idAgence, String nomAgence, BigDecimal chiffreAffaires) {}