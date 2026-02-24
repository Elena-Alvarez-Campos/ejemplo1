public class Animal {
    //Atributos
    private String color;
    private int altura;
    private int num_patas;
    //Constructor
    public Animal(String color,int altura, int num_patas){
        this.color=color;
        this.altura=altura;
        this.num_patas=num_patas;
    }
    //Setters
    //Getters
    public String comer(){
        return "Animal come";
    }
    public String dormir(){
        return "Animal duerme";
    }
    @Override
    public String toString(){
        return"Color: "+color+" Altura: "+altura+" Num patas: "+num_patas;
    }
}