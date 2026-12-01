package tn.connexion3b2._emeabirmersani.WebController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.connexion3b2._emeabirmersani.Domain.CategorieVehicule;
import tn.connexion3b2._emeabirmersani.Domain.StatutVehicule;
import tn.connexion3b2._emeabirmersani.Service.IVehiculeService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PutMapping("{id}")
    public VehiculeResponseDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeRequestDTO dto) {
        return vehiculeService.update(id, dto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("{idVehicule}/agences/{idAgence}")
    public VehiculeResponseDTO assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.assignToAgence(idVehicule, idAgence);
    }

    @PutMapping("{idVehicule}/equipements/{idEquipement}")
    public VehiculeResponseDTO assignToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.assignToEquipement(idVehicule, idEquipement);
    }

    @PutMapping("unassignToAgence/{idVehicule}/{idAgence}")
    public VehiculeResponseDTO unassignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.unassignToAgence(idVehicule, idAgence);
    }

    @PutMapping("unassignToEquipement/{idVehicule}/{idEquipement}")
    public VehiculeResponseDTO unassignToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.unassignToEquipement(idVehicule, idEquipement);
    }

    @GetMapping("listbycategorie/{categorie}")
    public List<VehiculeResumeDTO> afficherVehicules(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getAllBycategorie(categorie);
    }

    @GetMapping("listbycategorieAndtarif/{categorie}/{min}/{max}")
    public List<VehiculeResumeDTO> afficherVehiculesPartarif(@PathVariable CategorieVehicule categorie,
                                                              @PathVariable BigDecimal min,
                                                              @PathVariable BigDecimal max) {
        return vehiculeService.getAllBycategorieAndtarif(categorie, min, max);
    }

    @GetMapping("recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie,
                                                             @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifEntre(min, max);
    }

    @GetMapping("recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return vehiculeService.findByModeleContenant(motCle);
    }

    @GetMapping("recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @GetMapping("recherche/existe/{immatriculation}")
    public boolean existeImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existeImmatriculation(immatriculation);
    }

    @GetMapping("recherche/nombre/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @GetMapping("recherche/moins-chers")
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeService.findTop3MoinsChers();
    }

    @GetMapping("recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgence(agenceId);
    }

    @GetMapping("recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeService.findSansAgence();
    }

    @GetMapping("ville/{ville}")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    @GetMapping("equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @GetMapping("equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @GetMapping("client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @GetMapping("client/email/{email}")
    public List<VehiculeResumeDTO> findReservesParEmailClient(@PathVariable String email) {
        return vehiculeService.findReservesParEmailClient(email);
    }

    @GetMapping("jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeService.findJamaisReserves();
    }

    @GetMapping("maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @GetMapping("stats/par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeService.compterParAgence();
    }
}
