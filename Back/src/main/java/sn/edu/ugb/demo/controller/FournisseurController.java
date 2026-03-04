package sn.edu.ugb.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.ugb.demo.dto.FournisseurDto;
import sn.edu.ugb.demo.service.FournisseurService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/Fournisseurs")
@CrossOrigin(origins = "*") // CORS

public class FournisseurController {

    private final FournisseurService FournisseurService;

    public FournisseurController(FournisseurService FournisseurService) {
        this.FournisseurService = FournisseurService;
    }

    // ===================== GET ALL =====================
    @GetMapping
    public ResponseEntity<List<FournisseurDto>> getAll() {
        List<FournisseurDto> Fournisseurs = FournisseurService.findAll();
        return ResponseEntity.ok(Fournisseurs);
    }

    // ===================== GET BY ID =====================
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<FournisseurDto> FournisseurOpt = FournisseurService.getById(id);
        if (FournisseurOpt.isPresent()) {
            return ResponseEntity.ok(FournisseurOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Fournisseur avec id " + id + " non trouvé");
        }
    }

    // ===================== CREATE =====================
    @PostMapping
    public ResponseEntity<?> ajouterFournisseur(@RequestBody FournisseurDto FournisseurDto) {

        // Vérifications basiques
        if (FournisseurDto.getNom() == null || FournisseurDto.getNom().isBlank()) {
            return ResponseEntity.badRequest().body("Le nom du Fournisseur est obligatoire et ne peut pas être vide.");
        }
        if (FournisseurDto.getPrenom() == null) {
            return ResponseEntity.badRequest().body("Le prenom du Fournisseur est obligatoire.");
        }
        if (FournisseurDto.getAdresse() == null) {
            return ResponseEntity.badRequest().body("L'adresse du Fournisseur est obligatoire.");
        }
        if(FournisseurDto.getTelephone() == null) {
            return ResponseEntity.badRequest().body("Le numero de Telephone est obligatoire");
        }

        FournisseurDto created = FournisseurService.save(FournisseurDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ===================== UPDATE =====================
    @PutMapping("/{id}")
    public ResponseEntity<?> modifierFournisseur(
            @PathVariable Long id,
            @RequestBody FournisseurDto FournisseurDto) {

        // Vérifications basiques
        if (FournisseurDto.getNom() != null && FournisseurDto.getNom().isBlank()) {
            return ResponseEntity.badRequest().body("Le nom du Fournisseur ne peut pas être vide si fourni.");
        }

        try {
            FournisseurDto updated = FournisseurService.update(id, FournisseurDto);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Fournisseur avec id " + id + " non trouvé.");
        }
    }

    // ===================== DELETE =====================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerFournisseur(@PathVariable Long id) {
        try {
            FournisseurService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Fournisseur avec id " + id + " non trouvé.");
        }
    }




















    // ################## CETTE METHODE MARCHE SANS LES DTO ET MAPPER ###################

//
//    private final FournisseurService FournisseurService;
//
//    public FournisseurController(FournisseurService FournisseurService) {
//        this.FournisseurService = FournisseurService;
//    }
//
//    @GetMapping
//    public List<Fournisseur> getAll() {
//        return FournisseurService.findAll();
//    }
//
//    @GetMapping("/{id}")
//    public Fournisseur getById(@PathVariable Long id) {
//        return FournisseurService.findById(id);
//    }
//
//
//    @PostMapping
//    public Fournisseur ajouterFournisseur(@RequestBody Fournisseur Fournisseur) {
//        return FournisseurService.save(Fournisseur);
//    }
//
//    // PUT : modifier un Fournisseur
//    @PutMapping("/{id}")
//    public Fournisseur modifierFournisseur(
//            @PathVariable Long id,
//            @RequestBody Fournisseur Fournisseur) {
//        return FournisseurService.update(id, Fournisseur);
//    }
//
//    // DELETE logique : isDeleted = true
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> supprimerFournisseur(@PathVariable Long id) {
//        FournisseurService.delete(id);
//        return ResponseEntity.noContent().build();
//    }


//    @PostMapping
//    public Fournisseur create(@RequestBody Fournisseur Fournisseur) {
//        return FournisseurService.save(Fournisseur);
//    }
//
//    @PutMapping("/{id}")
//    public Fournisseur update(@PathVariable Long id, @RequestBody Fournisseur Fournisseur) {
//        return FournisseurService.update(id, Fournisseur);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id) {
//        FournisseurService.delete(id);
//    }



//    // GET : afficher uniquement les Fournisseurs non supprimés
//    @GetMapping
//    public List<Fournisseur> listerFournisseurs() {
//        return FournisseurService.findAll();
//    }
}


