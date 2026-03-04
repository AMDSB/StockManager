package sn.edu.ugb.demo.service;

import org.springframework.stereotype.Service;
import sn.edu.ugb.demo.dto.FournisseurDto;
import sn.edu.ugb.demo.entity.Fournisseur;
import sn.edu.ugb.demo.mappers.FournisseurMapper;
import sn.edu.ugb.demo.repository.FournisseurRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FournisseurService {


    private final FournisseurRepository FournisseurRepository;
    private final FournisseurMapper FournisseurMapper;

    public FournisseurService(FournisseurRepository FournisseurRepository,
                          FournisseurMapper FournisseurMapper) {
        this.FournisseurRepository = FournisseurRepository;
        this.FournisseurMapper = FournisseurMapper;
    }

    // 🔍 Find by id
    public FournisseurDto findById(Long id) {
        Fournisseur Fournisseur = FournisseurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fournisseur non trouvé"));

        return FournisseurMapper.toDto(Fournisseur);
    }

    // ➕ Ajouter un Fournisseur
    public FournisseurDto save(FournisseurDto FournisseurDto) {
        Fournisseur Fournisseur = FournisseurMapper.toEntity(FournisseurDto);
        Fournisseur.setDeleted(false);
        return FournisseurMapper.toDto(FournisseurRepository.save(Fournisseur));
    }

    // ✏️ Modifier un Fournisseur
    public FournisseurDto update(Long id, FournisseurDto FournisseurDetails) {

        Fournisseur Fournisseur = FournisseurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fournisseur non trouvé"));

        // Mise à jour partielle : on ne change que les champs non null
        if (FournisseurDetails.getNom() != null) {
            Fournisseur.setNom(FournisseurDetails.getNom());
        }
        if (FournisseurDetails.getPrenom() != null) {
            Fournisseur.setPrenom(FournisseurDetails.getPrenom());
        }
        if (FournisseurDetails.getAdresse() != null) {
            Fournisseur.setAdresse(FournisseurDetails.getAdresse());
        }
        if (FournisseurDetails.getTelephone() != null) {
            Fournisseur.setTelephone(FournisseurDetails.getTelephone());
        }

        return FournisseurMapper.toDto(FournisseurRepository.save(Fournisseur));
    }

    // 🗑️ Suppression logique (soft delete)
    public void delete(Long id) {

        Fournisseur Fournisseur = FournisseurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fournisseur non trouvé"));

        Fournisseur.setDeleted(true);
        FournisseurRepository.save(Fournisseur);
    }

    // 📄 Lister uniquement les Fournisseurs actifs
    public List<FournisseurDto> findAll() {
        return FournisseurRepository.findByIsDeletedFalse()
                .stream()
                .map(FournisseurMapper::toDto)
                .collect(Collectors.toList());
    }

    public Optional<FournisseurDto> getById(Long id) {
        return FournisseurRepository.findById(id)
                .filter(Fournisseur -> !Fournisseur.getDeleted())
                .map(FournisseurMapper::toDto)
                ;
    }


}
