package metodos;

public class Principal {

    public static void main(String[] args){
        int varX;
        int varY;

       int resultado = sumar ( 5, 4);
        System.out.println("El resultado de la suma es: " + resultado);

        float x;
        float y;

        float res2 = Operaciones.multiplicar(2, 16);
 System.out.println("El producto de X y Y es:" + res2);


    }

    private static int sumar(int varX, int varY) {
       // System.out.println("Hola desde un método");
     //   return 1234;
        return varX + varY;



    }


}
