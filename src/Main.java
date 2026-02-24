public class Main{

    public static void main(String[]args) throws Exception {
        Animal animal1 = new Animal("gris", 2, 3);
        System.out.println(animal1);
        //PERRO
        System.out.println("Perro");
        perro perro1 = new perro("dálmata", "gris", 6, 4);
        System.out.println(perro1);
        //GATO
        System.out.println("Gato");
        Gato Gato1 = new Gato("siamés","blanco",3,4);
        System.out.println(Gato1);
        //SERPIENTE
        System.out.println("Serpiente");
        Serpiente serpiente1 = new Serpiente(false,true,"amarillo",12,0);
        System.out.println(serpiente1);

    }
}
