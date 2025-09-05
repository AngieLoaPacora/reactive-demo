package herencia;

public class Consultor extends Persona{
    String nombre_consultores;
    int num_consultores;

    public Consultor(String nombre_consultores, int num_consultores, int id, String dni, String nombre, String apellido, String domicilio, String telefono) {
        super(id, dni, nombre, apellido, domicilio, telefono);
        this.nombre_consultores = nombre_consultores;
        this.num_consultores = num_consultores;
    }

    Consultor() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getNombre_consultores() {
        return nombre_consultores;
    }

    public void setNombre_consultores(String nombre_consultores) {
        this.nombre_consultores = nombre_consultores;
    }

    public int getNum_consultores() {
        return num_consultores;
    }

    public void setNum_consultores(int num_consultores) {
        this.num_consultores = num_consultores;
    }
    
    
    
    
}
