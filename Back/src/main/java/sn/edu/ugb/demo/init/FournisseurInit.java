package sn.edu.ugb.demo.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import sn.edu.ugb.demo.entity.Fournisseur;
import sn.edu.ugb.demo.repository.FournisseurRepository;

@Component
@Profile({"test"})
public class FournisseurInit implements CommandLineRunner {

    private final FournisseurRepository FournisseurRepository;

    public FournisseurInit(FournisseurRepository FournisseurRepository) {
        this.FournisseurRepository = FournisseurRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Initialisation de la liste des Fournisseurs");
        Fournisseur f1 = Fournisseur.builder()
                .nom("Duck")
                .prenom("Daffy")
                .adresse("Williams Burg")
                .Telephone("776893365")
                .isDeleted(false)
                .build();
        FournisseurRepository.save(f1);

        FournisseurRepository.save(
                Fournisseur.builder()
                        .nom("Porky")
                        .prenom("Pig")
                        .adresse("NYC")
                        .Telephone("756904577")
                        .isDeleted(true)
                        .build()

        );



    }


}
