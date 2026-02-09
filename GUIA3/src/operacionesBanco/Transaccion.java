package operacionesBanco;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaccion {

    private static int contador = 1;

    public int id;
    public String fecha;
    public String tipo;
    public String descripcion;
    public double monto;
    public double saldo;

    public Transaccion(String tipo, String descripcion, double monto, double saldo){
        this.id = contador++;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.monto = monto;
        this.saldo = saldo;

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.fecha = LocalDateTime.now().format(formato);
    }

    public String mostrarTransaccion(){
        return String.format("%d.| %s| %s |%s |$ %.2f |$ %.2f|",
                id, fecha, tipo, descripcion, monto, saldo);
    }

}
