package Builder_exemple1_modifier;
public class Produit {

    private String partieA;
    private String partieB;

    public void setPartieA(String partieA) {
        this.partieA = partieA;
    }

    public void setPartieB(String partieB) {
        this.partieB = partieB;
    }

    public void afficher() {
        System.out.println("Partie A : " + partieA);
        System.out.println("Partie B : " + partieB);
    }
}
