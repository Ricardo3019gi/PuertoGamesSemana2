package duoc.puertogames.app;

import model.Cliente;
import model.Direccion;

    public class Main {
        public static void main(String[] args) {

            Direccion dir = new Direccion("Av. O'Higgins", "1234", "Concepción", "Biobío", "4070000");
            Cliente cliente = new Cliente("María Pérez", "maria.perez@example.com", "+56 9 6123 4567", dir);
            System.out.println(cliente.toString());
            cliente.getDireccion().setNumero("1234-B");
            System.out.println("\n-- Después de actualizar número de dirección --");
            System.out.println(cliente);
        }
    }
}
