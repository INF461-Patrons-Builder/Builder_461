package Builder_example2_modifier;

public class OrdinateurPortableBuilder implements OrdinateurBuilder {

    private Ordinateur ordinateur;

    public OrdinateurPortableBuilder() {
        ordinateur = new Ordinateur();
    }

    @Override
    public void construireProcesseur() {
        ordinateur.setProcesseur("Intel Core i5");
    }

    @Override
    public void construireRam() {
        ordinateur.setRam("16 Go");
    }

    @Override
    public void construireStockage() {
        ordinateur.setStockage("SSD 512 Go");
    }

    @Override
    public void construireCarteGraphique() {
        ordinateur.setCarteGraphique("Intel Iris Xe");
    }

    @Override
    public void construireSystemeExploitation() {
        ordinateur.setSystemeExploitation("Ubuntu Linux");
    }

    @Override
    public Ordinateur getOrdinateur() {
        return ordinateur;
    }
}
