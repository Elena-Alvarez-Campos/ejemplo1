public class perro extends Animal{
    //Atributos
    private String raza;
    //Constructor
    public perro(String raza,String color,int altura,int num_patas) {
        super(color,altura,num_patas);
        this.raza=raza;
    }
    public void ladrar(){
        System.out.println("Perro ladra");
    }
    public void jugar(){
        System.out.println("Perro juega");
    }
    @Override
    public String toString(){
        return super.toString()+" raza perro:"+raza;
    }
}
