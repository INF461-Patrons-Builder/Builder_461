package Builder_exemple2;

public class Client {

    public static void main(String[] args){

    Directeur directeur = new Directeur();

    System.out.println(".....................Pizza Reine Fabriquee.................");
    directeur.construirePizzaReine().print();

    System.out.println(".....................Pizza piquante.................");
    directeur.construirePizzaReine().print();
    }
}
