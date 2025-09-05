package logica;

public class POO {

    public static void main(String[] args) {
        Alumno alu1 = new Alumno();
        Alumno alu2 = new Alumno(5, "Angie", "Loa Pacora");
        
        System.out.println("La id del alumno 2 es: " + alu2.getId());
        System.out.println("El nombre es: " + alu2.getNombre());
        System.out.println("El apellido es: " + alu2.getApellido());
                       
        // int id = alu2.getId() es lo mismo que la linea anterior, solo es otra forma de colocarla;
        
        alu1.setId(8);
        alu1.setNombre("Suscribete");
        alu1.setApellido("TodoCode");
        
        System.out.println("----------------------");
        System.out.println("La id del alumno 2 es: " + alu1.getId());
        System.out.println("El nombre es: " + alu1.getNombre());
        System.out.println("El apellido es: " + alu1.getApellido());
        
        System.out.println("----------------------");
        alu2.setId(35);
                System.out.println("La id del alumno 2 es: " + alu2.getId());
        System.out.println("El nombre es: " + alu2.getNombre());
        System.out.println("El apellido es: " + alu2.getApellido());
    }
    
}
