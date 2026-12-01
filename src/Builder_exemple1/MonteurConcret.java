package Builder_exemple1;

import Builder_exemple1_modifier.Produit;

public class MonteurConcret extends MonteurAbstrait {

    private Produit produit;

    public MonteurConcret() {
        produit = new Produit();
    }

    @Override
    public void construirePartieA() {
        // Construction de la partie A
    }

    @Override
    public void construirePartieB() {
        // Construction de la partie B
    }

    public Produit getProduit() {
        return produit;
    }
}
