import operacionesBanco.*;
import mantenimientoCuenta.*;
import java.util.*;

public class Principal {
    public static void main(String[] args) {
        ClienteDatos();

    }
    static void ClienteDatos(){

        Scanner reader = new Scanner(System.in);
        MantenimientoCuentaCliente gestion = new MantenimientoCuentaCliente();

        int opcion;

        do{
            System.out.println("\n====== MENU ======");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Abrir cuenta de ahorro");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = reader.nextInt();
            reader.nextLine();

            switch(opcion){
                case 1:
                    gestion.registrarCliente();
                    break;
                case 2:
                    gestion.crearCuenta();
                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        }while(opcion != 3);
    }

    }


