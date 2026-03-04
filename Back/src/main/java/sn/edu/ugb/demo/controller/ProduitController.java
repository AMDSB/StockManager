package sn.edu.ugb.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.ugb.demo.dto.ProduitDto;
import sn.edu.ugb.demo.service.ProduitService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/produits")
@CrossOrigin(origins = "*") // CORS

    public class ProduitController {

        private final ProduitService produitService;

        public ProduitController(ProduitService produitService) {
            this.produitService = produitService;
        }

        // ===================== GET ALL =====================
        @GetMapping
        public ResponseEntity<List<ProduitDto>> getAll() {
            List<ProduitDto> produits = produitService.findAll();
            return ResponseEntity.ok(produits);
        }

        // ===================== GET BY ID =====================
        @GetMapping("/{id}")
        public ResponseEntity<?> getById(@PathVariable Long id) {
            Optional<ProduitDto> produitOpt = produitService.getById(id);
            if (produitOpt.isPresent()) {
                return ResponseEntity.ok(produitOpt.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Produit avec id " + id + " non trouvé");
            }
        }

    // ===================== CREATE =====================
        @PostMapping
        public ResponseEntity<?> ajouterProduit(@RequestBody ProduitDto produitDto) {

            // Vérifications basiques
            if (produitDto.getNom() == null || produitDto.getNom().isBlank()) {
                return ResponseEntity.badRequest().body("Le nom du produit est obligatoire et ne peut pas être vide.");
            }
            if (produitDto.getPrix() == null) {
                return ResponseEntity.badRequest().body("Le prix du produit est obligatoire.");
            }
            if (produitDto.getQuantite() == null) {
                return ResponseEntity.badRequest().body("La quantité du produit est obligatoire.");
            }

            ProduitDto created = produitService.save(produitDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        }

        // ===================== UPDATE =====================
        @PutMapping("/{id}")
        public ResponseEntity<?> modifierProduit(
                @PathVariable Long id,
                @RequestBody ProduitDto produitDto) {

            // Vérifications basiques
            if (produitDto.getNom() != null && produitDto.getNom().isBlank()) {
                return ResponseEntity.badRequest().body("Le nom du produit ne peut pas être vide si fourni.");
            }

            try {
                ProduitDto updated = produitService.update(id, produitDto);
                return ResponseEntity.ok(updated);
            } catch (RuntimeException e) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Produit avec id " + id + " non trouvé.");
            }
        }

        // ===================== DELETE =====================
        @DeleteMapping("/{id}")
        public ResponseEntity<?> supprimerProduit(@PathVariable Long id) {
            try {
                produitService.delete(id);
                return ResponseEntity.noContent().build();
            } catch (RuntimeException e) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Produit avec id " + id + " non trouvé.");
            }
        }




















    // ################## CETTE METHODE MARCHE SANS LES DTO ET MAPPER ###################

//
//    private final ProduitService produitService;
//
//    public ProduitController(ProduitService produitService) {
//        this.produitService = produitService;
//    }
//
//    @GetMapping
//    public List<Produit> getAll() {
//        return produitService.findAll();
//    }
//
//    @GetMapping("/{id}")
//    public Produit getById(@PathVariable Long id) {
//        return produitService.findById(id);
//    }
//
//
//    @PostMapping
//    public Produit ajouterProduit(@RequestBody Produit produit) {
//        return produitService.save(produit);
//    }
//
//    // PUT : modifier un produit
//    @PutMapping("/{id}")
//    public Produit modifierProduit(
//            @PathVariable Long id,
//            @RequestBody Produit produit) {
//        return produitService.update(id, produit);
//    }
//
//    // DELETE logique : isDeleted = true
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> supprimerProduit(@PathVariable Long id) {
//        produitService.delete(id);
//        return ResponseEntity.noContent().build();
//    }


//    @PostMapping
//    public Produit create(@RequestBody Produit produit) {
//        return produitService.save(produit);
//    }
//
//    @PutMapping("/{id}")
//    public Produit update(@PathVariable Long id, @RequestBody Produit produit) {
//        return produitService.update(id, produit);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id) {
//        produitService.delete(id);
//    }



//    // GET : afficher uniquement les produits non supprimés
//    @GetMapping
//    public List<Produit> listerProduits() {
//        return produitService.findAll();
//    }
}


