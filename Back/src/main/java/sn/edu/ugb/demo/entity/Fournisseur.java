package sn.edu.ugb.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

public class Fournisseur {


    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @Column(nullable = false)
    private String nom;

    @Setter
    @Getter
    @Column(nullable = false)
    private String prenom;

    @Setter
    @Getter
    @Column(nullable = false)
    private String Telephone;

    @Setter
    @Getter
    @Column(nullable = false)
    private String adresse;

    @Column(columnDefinition = "boolean default false")
    private Boolean isDeleted = false;

    public Boolean getDeleted() {
        return isDeleted;
    }

    public void setDeleted(Boolean deleted) {
        isDeleted = deleted;
    }
}
