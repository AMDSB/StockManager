package sn.edu.ugb.demo.mappers;

import sn.edu.ugb.demo.dto.ProduitDto;
import sn.edu.ugb.demo.entity.Produit;

public interface ProduitMapper {

    ProduitDto toDto(Produit produit);

    Produit toEntity(ProduitDto dto);
}
