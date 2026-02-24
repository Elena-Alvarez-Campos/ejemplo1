
public class Serpiente extends Animal {
    //Atributo
    private boolean esVenenosa;
    private boolean tieneCascabel;
    //Constructor
    public Serpiente(boolean esVenenosa, boolean tieneCascabel, String color, int altura, int num_patas){
        super(color, altura, num_patas);
        this.esVenenosa=esVenenosa;
        this.tieneCascabel=tieneCascabel;
    }
    public void reptar(){
        System.out.println("Serpiente repta");
    }
    public void mudaPiel(){
        System.out.println("Serpiente muda");
    }

    @Override
    public String toString(){
        return super.toString()+" es venenosa: "+esVenenosa+" tiene cascabel: "+tieneCascabel;
    }
}
