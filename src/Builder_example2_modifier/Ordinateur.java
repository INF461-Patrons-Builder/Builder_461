package Builder_example2_modifier;

public class Ordinateur {

    private String processeur;
    private String ram;
    private String stockage;
    private String carteGraphique;
    private String systemeExploitation;

    public void setProcesseur(String processeur) {
        this.processeur = processeur;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public void setStockage(String stockage) {
        this.stockage = stockage;
    }

    public void setCarteGraphique(String carteGraphique) {
        this.carteGraphique = carteGraphique;
    }

    public void setSystemeExploitation(String systemeExploitation) {
        this.systemeExploitation = systemeExploitation;
    }

    public void afficherConfiguration() {
        System.out.println("Processeur : " + processeur);
        System.out.println("RAM : " + ram);
        System.out.println("Stockage : " + stockage);
        System.out.println("Carte graphique : " + carteGraphique);
        System.out.println("Système d'exploitation : " + systemeExploitation);
    }
}
