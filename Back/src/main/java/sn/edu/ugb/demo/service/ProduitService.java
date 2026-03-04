package sn.edu.ugb.demo.service;

import org.springframework.stereotype.Service;
import sn.edu.ugb.demo.dto.ProduitDto;
import sn.edu.ugb.demo.entity.Produit;
import sn.edu.ugb.demo.mappers.ProduitMapper;
import sn.edu.ugb.demo.repository.ProduitRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProduitService {


    private final ProduitRepository produitRepository;
    private final ProduitMapper produitMapper;

    public ProduitService(ProduitRepository produitRepository,
                          ProduitMapper produitMapper) {
        this.produitRepository = produitRepository;
        this.produitMapper = produitMapper;
    }

    // 🔍 Find by id
    public ProduitDto findById(Long id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        return produitMapper.toDto(produit);
    }

    // ➕ Ajouter un produit
    public ProduitDto save(ProduitDto produitDto) {
        Produit produit = produitMapper.toEntity(produitDto);
        produit.setIsDeleted(false);
        return produitMapper.toDto(produitRepository.save(produit));
    }

    // ✏️ Modifier un produit
    public ProduitDto update(Long id, ProduitDto produitDetails) {

        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        // Mise à jour partielle : on ne change que les champs non null
        if (produitDetails.getNom() != null) {
            produit.setNom(produitDetails.getNom());
        }
        if (produitDetails.getPrix() != null) {
            produit.setPrix(produitDetails.getPrix());
        }
        if (produitDetails.getQuantite() != null) {
            produit.setQuantite(produitDetails.getQuantite());
        }
        if (produitDetails.getDescription() != null) {
            produit.setDescription(produitDetails.getDescription());
        }

        return produitMapper.toDto(produitRepository.save(produit));
    }

    // 🗑️ Suppression logique (soft delete)
    public void delete(Long id) {

        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        produit.setIsDeleted(true);
        produitRepository.save(produit);
    }

    // 📄 Lister uniquement les produits actifs
    public List<ProduitDto> findAll() {
        return produitRepository.findByIsDeletedFalse()
                .stream()
                .map(produitMapper::toDto)
                .collect(Collectors.toList());
    }

    public Optional<ProduitDto> getById(Long id) {
        return produitRepository.findById(id)
                .filter(produit -> !produit.getIsDeleted())
                .map(produitMapper::toDto)
                ;
    }


    // ################## CETTE METHODE MARCHE SANS LES DTO ET MAPPER ###################

//
//
//    private final ProduitRepository produitRepository;
//
//    public ProduitService(ProduitRepository produitRepository) {
//        this.produitRepository = produitRepository;
//    }
//
//
//    public Produit findById(Long id) {
//        return produitRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
//    }
//
//    // ➕ Ajouter un produit
//    public Produit save(Produit produit) {
//        produit.setIsDeleted(false);
//        return produitRepository.save(produit);
//    }
//
//    // ✏️ Modifier un produit
//    public Produit update(Long id, Produit produitDetails) {
//        Produit produit = produitRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
//
//        produit.setNom(produitDetails.getNom());
//        produit.setPrix(produitDetails.getPrix());
//        produit.setQuantite(produitDetails.getQuantite());
//        produit.setDescription(produitDetails.getDescription());
//
//        return produitRepository.save(produit);
//    }
//
//    // 🗑️ Suppression logique (soft delete)
//    public void delete(Long id) {
//        Produit produit = produitRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
//
//        produit.setIsDeleted(true);
//        produitRepository.save(produit);
//    }
//
//    // 📄 Lister uniquement les produits actifs
//    public List<Produit> findAll() {
//        return produitRepository.findByIsDeletedFalse();
//    }



    //    public List<Produit> findAll() {
//        return produitRepository.findAll();
//    }

//    public Produit save(Produit produit) {
//        return produitRepository.save(produit);
//    }

//    public Produit update(Long id, Produit produit) {
//        Produit existing = findById(id);
//
//        existing.setNom(produit.getNom());
//        existing.setPrix(produit.getPrix());
//        existing.setQuantite(produit.getQuantite());
//        existing.setDescription(produit.getDescription());
//
//        return produitRepository.save(existing);
//    }

//    public void delete(Long id) {
//        produitRepository.deleteById(id);
//    }




}
