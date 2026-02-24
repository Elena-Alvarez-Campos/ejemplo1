public class Gato extends Animal{
    //Atributos
    private String raza;
    //Constructor
    public Gato(String raza, String color, int altura, int num_patas){
        super(color,altura,num_patas);
        this.raza=raza;
    }
    public void maullar(){
        System.out.println("Miau");
    }
    public void arañar(){
        System.out.println("Gato araña");
    }

    @Override
    public String toString(){
        return super.toString()+" raza:"+raza;
    }
}
