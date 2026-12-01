package Builder_example2_modifier;

public class Client {

    public static void main(String[] args) {

        Directeur directeur = new Directeur();

        // Fabrication d'un ordinateur de bureau
        OrdinateurBuilder bureauBuilder = new OrdinateurBureauBuilder();

        directeur.construireOrdinateur(bureauBuilder);

        Ordinateur ordinateurBureau = bureauBuilder.getOrdinateur();

        System.out.println("=== ORDINATEUR DE BUREAU ===");
        ordinateurBureau.afficherConfiguration();


        // Fabrication d'un ordinateur portable
        OrdinateurBuilder portableBuilder = new OrdinateurPortableBuilder();

        directeur.construireOrdinateur(portableBuilder);

        Ordinateur ordinateurPortable = portableBuilder.getOrdinateur();

        System.out.println("\n=== ORDINATEUR PORTABLE ===");
        ordinateurPortable.afficherConfiguration();
    }
}
