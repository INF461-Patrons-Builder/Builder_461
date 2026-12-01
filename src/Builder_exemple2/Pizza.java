package Builder_exemple2;

public class Pizza {
    private String pate = "";
    private String sauce = "";
    private String garniture = "";
    public void setPate(String pate){
        this.pate = pate;
    }
    public void setSauce(String Sauce){
        this.sauce = sauce;
    }
    public void setGarniture(String garniture){
        this.garniture = garniture;
    }

    public void print(){
        System.out.println(this.toString());
        System.out.println("pate = " + this.pate + "\n Sauce = " + this.sauce + "\n Garniture = " + this.garniture);
    }
}
