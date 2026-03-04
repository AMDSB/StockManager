package sn.edu.ugb.demo.mappers.impl;

import org.springframework.stereotype.Component;
import sn.edu.ugb.demo.dto.FournisseurDto;
import sn.edu.ugb.demo.entity.Fournisseur;
import sn.edu.ugb.demo.mappers.FournisseurMapper;

@Component
public class FournisseurMapperImpl implements FournisseurMapper {

    @Override
    public FournisseurDto toDto(Fournisseur Fournisseur) {
        if (Fournisseur == null) {
            return null;
        }

        FournisseurDto dto = new FournisseurDto();
        dto.setId(Fournisseur.getId());
        dto.setNom(Fournisseur.getNom());
        dto.setPrenom(Fournisseur.getPrenom());
        dto.setTelephone(Fournisseur.getTelephone());
        dto.setAdresse(Fournisseur.getAdresse());
        dto.setDeleted(Fournisseur.getDeleted());

        return dto;
    }

    @Override
    public Fournisseur toEntity(FournisseurDto dto) {
        if (dto == null) {
            return null;
        }

        Fournisseur Fournisseur = new Fournisseur();
        Fournisseur.setId(dto.getId());
        Fournisseur.setNom(dto.getNom());
        Fournisseur.setPrenom(dto.getPrenom());
        Fournisseur.setAdresse(dto.getAdresse());
        Fournisseur.setTelephone(dto.getTelephone());

        // Valeur par défaut si null
        if (dto.getDeleted() == null) {
            Fournisseur.setDeleted(false);
        } else {
            Fournisseur.setDeleted(dto.getDeleted());
        }

        return Fournisseur;
    }
}
