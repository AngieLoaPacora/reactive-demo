package servicio;

import domain.Cliente;

import java.util.ArrayList;

public class ClienteServicio {

 public static void main(String[] args) {

ArrayList<Cliente> cliente = new ArrayList<>();

cliente.add(new Cliente("Liliana", "Perez", " 458154454", "amarillo@gmail.com"));
for(Cliente c: cliente){
    System.out.println(c);



}



 }
}
