import Builder_exemple1_modifier.Directeur;
import Builder_exemple1_modifier.MonteurConcret;
import Builder_exemple1_modifier.Produit;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // Création du monteur concret
        MonteurConcret monteur = new MonteurConcret();

        // Création du directeur
        Directeur directeur = new Directeur(
                Arrays.asList(monteur)
        );

        // Construction du produit
        directeur.construire();

        // Récupération du produit final
        Produit ordinateur = monteur.getProduit();

        // Affichage du produit
        ordinateur.afficher();
    }
}
//main de l'exemple 1 modifier;