package com.example.demo.config;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CompteRepository compteRepository;

    public DataInitializer(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Vérifier si la base de données est déjà peuplée
        if (compteRepository.count() == 0) {
            // Insérer des comptes de test
            Compte compte1 = new Compte(null, 5000.0, new Date(), TypeCompte.COURANT);
            Compte compte2 = new Compte(null, 10000.0, new Date(), TypeCompte.EPARGNE);
            Compte compte3 = new Compte(null, 2500.0, new Date(), TypeCompte.COURANT);
            Compte compte4 = new Compte(null, 15000.0, new Date(), TypeCompte.EPARGNE);
            Compte compte5 = new Compte(null, 750.0, new Date(), TypeCompte.COURANT);

            compteRepository.save(compte1);
            compteRepository.save(compte2);
            compteRepository.save(compte3);
            compteRepository.save(compte4);
            compteRepository.save(compte5);

            System.out.println("Données initiales insérées dans la base de données : 5 comptes créés");
        }
    }
}

