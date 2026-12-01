package tn.connexion3b2._emeabirmersani.Service;

import tn.connexion3b2._emeabirmersani.Domain.CategorieVehicule;
import tn.connexion3b2._emeabirmersani.Domain.StatutVehicule;
import tn.connexion3b2._emeabirmersani.WebController.NbVehiculesAgenceDTO;
import tn.connexion3b2._emeabirmersani.WebController.VehiculeRequestDTO;
import tn.connexion3b2._emeabirmersani.WebController.VehiculeResponseDTO;
import tn.connexion3b2._emeabirmersani.WebController.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);

    void deleteById(Long id);

    VehiculeResponseDTO assignToAgence(Long idVehicule, Long idAgence);

    VehiculeResponseDTO assignToEquipement(Long idVehicule, Long idEquipement);

    VehiculeResponseDTO unassignToAgence(Long idVehicule, Long idAgence);

    VehiculeResponseDTO unassignToEquipement(Long idVehicule, Long idEquipement);

    List<VehiculeResumeDTO> getAllBycategorie(CategorieVehicule categorie);

    List<VehiculeResumeDTO> getAllBycategorieAndtarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> findByMarque(String marque);

    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> findByModeleContenant(String motCle);

    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);

    boolean existeImmatriculation(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<VehiculeResumeDTO> findTop3MoinsChers();

    List<VehiculeResumeDTO> findByAgence(Long agenceId);

    List<VehiculeResumeDTO> findSansAgence();

    List<VehiculeResumeDTO> findByVilleAgence(String ville);

    List<VehiculeResumeDTO> findByEquipement(String libelle);

    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDTO> findReservesParClient(Long clientId);

    List<VehiculeResumeDTO> findReservesParEmailClient(String email);

    List<VehiculeResumeDTO> findJamaisReserves();

    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);

    List<NbVehiculesAgenceDTO> compterParAgence();
}
