package banque;

import java.io.Serializable;
import java.time.LocalDate;

public class AssuranceVie implements Serializable {

    private LocalDate dateFin;
    private double taux;

    public AssuranceVie(LocalDate dateFin, Double taux) {
        this.dateFin = dateFin;
        this.taux = taux;
    }
}
