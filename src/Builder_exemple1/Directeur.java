package Builder_exemple1;

import java.util.List;

public class Directeur {

    private List<MonteurAbstrait> monteurs;

    public Directeur(List<MonteurAbstrait> monteurs) {
        this.monteurs = monteurs;
    }

    public void construire() {

        for (MonteurAbstrait monteur : monteurs) {

            monteur.construirePartieA();

            monteur.construirePartieB();
        }
    }
}
