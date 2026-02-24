import banque.*;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;

public class Banque {

    static void main() {
        try (EntityManagerFactory emf =
                     Persistence.createEntityManagerFactory("banque");
             EntityManager em = emf.createEntityManager()) {

            em.getTransaction().begin();

            Adresse adresse = new Adresse(7, "rue du test", 44100, "Paris");
            em.persist(adresse);

            Client client = new Client("ORNH", "Martin",  LocalDate.of(2003, 7, 7));
            em.persist(client);

            BanqueClass banque = new BanqueClass("Crédit Agricole");
            em.persist(banque);

            Compte compte = new Compte(19200.0);
            em.persist(compte);

            Operation operation = new Operation(LocalDate.of(2024, 3, 10), 200.0, "Retrait");
            em.persist(operation);

            em.getTransaction().commit();

        }
    }

}
