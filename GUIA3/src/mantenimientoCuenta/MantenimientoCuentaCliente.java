package mantenimientoCuenta;
import operacionesBanco.*;
import  java.util.*;

public class MantenimientoCuentaCliente {
    private ArrayList<Cliente> listaClientes = new ArrayList<>();
    private ArrayList<CuentaAhorro> listaCuentas = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void registrarCliente(){

        System.out.println("\n--- Registrar Nuevo Cliente ---");

        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Ingrese DUI: ");
        String dui = sc.nextLine();

        Cliente nuevo = new Cliente(nombre, apellido, dui);
        listaClientes.add(nuevo);

        mostrarClientes();
    }

    public void mostrarClientes(){

        System.out.println("\nClientes registrados (" + listaClientes.size() + "):");
        System.out.println("# Datos del Cliente");

        for(int i = 0; i < listaClientes.size(); i++){
            System.out.println((i+1) + ". " + listaClientes.get(i).DatosCliente());
        }

        System.out.println("-> Presione Enter para retornar al menu");
        sc.nextLine();
    }

    public void crearCuenta(){
        if(listaClientes.isEmpty()){
            System.out.println("No hay clientes registrados.");
            return;
        }

        System.out.println("\nClientes registrados (" + listaClientes.size() + "):");
        System.out.println("# Datos del Cliente");

        for(int i = 0; i < listaClientes.size(); i++){
            System.out.println((i+1) + ". " + listaClientes.get(i).DatosCliente());
        }

        System.out.print("\nSeleccione el número de la persona que desea crear una cuenta de ahorro: ");
        int opcion = sc.nextInt();
        sc.nextLine();

        if(opcion < 1 || opcion > listaClientes.size()){
            System.out.println("Número inválido.");
            return;
        }

        Cliente clienteSeleccionado = listaClientes.get(opcion - 1);
        System.out.println("Cliente seleccionado: " + clienteSeleccionado.DatosCliente());

        //Solicitar datos
        System.out.print("Ingrese monto inicial para apertura: ");
        double monto = sc.nextDouble();
        sc.nextLine();


        if(monto <= 0){
            System.out.println("El monto debe ser mayor que 0.");
            return;
        }

        // Crear cuenta
        CuentaAhorro nuevaCuenta = new CuentaAhorro(clienteSeleccionado, monto);
        listaCuentas.add(nuevaCuenta);

        System.out.println("\n* Titular de Cuenta: " + clienteSeleccionado.DatosCliente());
        System.out.println("* Saldo actual: $ " + monto);

        System.out.println(" id.|fecha | Tipo transaccion |Descripcion |Monto |Saldo |");

        for(Transaccion t : nuevaCuenta.listaTransacciones){
            System.out.println(" " + t.mostrarTransaccion());
        }

        System.out.println("-> Presione Enter para retornar al menu");
        sc.nextLine();

    }

}
