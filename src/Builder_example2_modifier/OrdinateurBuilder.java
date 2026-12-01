package Builder_example2_modifier;

public interface OrdinateurBuilder {

    void construireProcesseur();

    void construireRam();

    void construireStockage();

    void construireCarteGraphique();

    void construireSystemeExploitation();

    Ordinateur getOrdinateur();
}
