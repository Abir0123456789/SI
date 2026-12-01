package tn.connexion3b2._emeabirmersani.WebController;

import lombok.Getter;
import lombok.Setter;
import tn.connexion3b2._emeabirmersani.Domain.CategorieVehicule;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeDTO {

    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarif;

}
