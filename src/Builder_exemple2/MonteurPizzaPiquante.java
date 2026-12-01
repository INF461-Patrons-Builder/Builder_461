package Builder_exemple2;

public class MonteurPizzaPiquante extends MonteurPizza {
    @Override
    public void monterPate() {
        pizza.setPate("feuilletee");
    }

    public void monterSauce(){
        pizza.setSauce("piquante");
    }

    public void monterGarniture(){
        pizza.setGarniture("pepperoni+salami");
    }
}
