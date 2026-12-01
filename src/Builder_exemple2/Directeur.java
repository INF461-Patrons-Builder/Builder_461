package Builder_exemple2;

public class Directeur {
    //construire pizza reine
    public Pizza construirePizzaPiquante(){
        MonteurPizza pizzap = new MonteurPizzaPiquante();

        return pizzap.getPizza();
    }

    public Pizza construirePizzaReine(){
        MonteurPizza pizzaReine = new MonteurPizzaReine();

        return pizzaReine.getPizza();
    }
}
