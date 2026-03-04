package sn.edu.ugb.demo.mappers.impl;

import org.springframework.stereotype.Component;
import sn.edu.ugb.demo.dto.ProduitDto;
import sn.edu.ugb.demo.entity.Produit;
import sn.edu.ugb.demo.mappers.ProduitMapper;

@Component
public class ProduitMapperImpl implements ProduitMapper {

    @Override
    public ProduitDto toDto(Produit produit) {
        if (produit == null) {
            return null;
        }

        ProduitDto dto = new ProduitDto();
        dto.setId(produit.getId());
        dto.setNom(produit.getNom());
        dto.setPrix(produit.getPrix());
        dto.setQuantite(produit.getQuantite());
        dto.setDescription(produit.getDescription());
        dto.setIsDeleted(produit.getIsDeleted());

        return dto;
    }

    @Override
    public Produit toEntity(ProduitDto dto) {
        if (dto == null) {
            return null;
        }

        Produit produit = new Produit();
        produit.setId(dto.getId());
        produit.setNom(dto.getNom());
        produit.setPrix(dto.getPrix());
        produit.setQuantite(dto.getQuantite());
        produit.setDescription(dto.getDescription());

        // Valeur par défaut si null
        if (dto.getIsDeleted() == null) {
            produit.setIsDeleted(false);
        } else {
            produit.setIsDeleted(dto.getIsDeleted());
        }

        return produit;
    }
}
