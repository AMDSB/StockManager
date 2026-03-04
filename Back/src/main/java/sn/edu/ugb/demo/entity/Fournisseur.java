package sn.edu.ugb.demo.entity;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "fournisseurs")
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
