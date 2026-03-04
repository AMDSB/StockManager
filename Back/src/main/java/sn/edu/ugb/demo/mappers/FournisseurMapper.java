package sn.edu.ugb.demo.mappers;

import sn.edu.ugb.demo.dto.FournisseurDto;
import sn.edu.ugb.demo.entity.Fournisseur;

public interface FournisseurMapper {

    FournisseurDto toDto(Fournisseur Fournisseur);

    Fournisseur toEntity(FournisseurDto dto);
}
