package Builder_example2_modifier;

public class OrdinateurBureauBuilder implements OrdinateurBuilder {

    private Ordinateur ordinateur;

    public OrdinateurBureauBuilder() {
        ordinateur = new Ordinateur();
    }

    @Override
    public void construireProcesseur() {
        ordinateur.setProcesseur("Intel Core i7");
    }

    @Override
    public void construireRam() {
        ordinateur.setRam("32 Go");
    }

    @Override
    public void construireStockage() {
        ordinateur.setStockage("SSD 1 To");
    }

    @Override
    public void construireCarteGraphique() {
        ordinateur.setCarteGraphique("NVIDIA RTX 4060");
    }

    @Override
    public void construireSystemeExploitation() {
        ordinateur.setSystemeExploitation("Windows 11");
    }

    @Override
    public Ordinateur getOrdinateur() {
        return ordinateur;
    }
}
