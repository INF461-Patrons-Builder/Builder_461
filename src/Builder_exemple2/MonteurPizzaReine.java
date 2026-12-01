package Builder_exemple2;

public class MonteurPizzaReine extends MonteurPizza {

    @Override
    public void monterPate(){
        pizza.setPate("cuissee");
    }
    public void monterSauce(){
        pizza.setSauce("douce");
    }
    public void monterGarniture() {
        pizza.setGarniture("jambon+champignon");
    }
}
