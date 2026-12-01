package Builder_exemple1_modifier;

public class MonteurConcret extends MonteurAbstrait {

    private Produit produit;

    public MonteurConcret() {
        produit = new Produit();
    }

    @Override
    public void construirePartieA() {
        produit.setPartieA("Processeur Intel Core i9");
    }

    @Override
    public void construirePartieB() {
        produit.setPartieB("32 Go de RAM");
    }

    public Produit getProduit() {
        return produit;
    }
}
