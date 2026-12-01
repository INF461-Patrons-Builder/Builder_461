package Builder_example2_modifier;

public class Directeur {

    public void construireOrdinateur(OrdinateurBuilder builder) {

        builder.construireProcesseur();

        builder.construireRam();

        builder.construireStockage();

        builder.construireCarteGraphique();

        builder.construireSystemeExploitation();
    }
}
