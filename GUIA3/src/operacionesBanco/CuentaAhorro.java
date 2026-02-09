package operacionesBanco;
import java.util.ArrayList;


public class CuentaAhorro {
    public Cliente titular;
    public double saldo;
    public ArrayList<Transaccion> listaTransacciones;

    //Constructor
    public CuentaAhorro(Cliente titular, double montoInicial){

        this.titular = titular;
        this.saldo = montoInicial;
        this.listaTransacciones = new ArrayList<>();

        // Registrar la transacción de apertura
        Transaccion apertura = new Transaccion(
                "Deposito",
                "apertura de cuenta",
                montoInicial,
                saldo
        );

        listaTransacciones.add(apertura);
    }

}
