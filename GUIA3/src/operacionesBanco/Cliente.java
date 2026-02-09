package operacionesBanco;
import java.util.*;

public class Cliente {
    public String dui;
    public String nombre;
    public String apellido;

    //metodo constructor
    public Cliente(String nom, String apell, String dui){
        this.nombre = nom;
        this.apellido = apell;
        this.dui=dui;
    }
    public String DatosCliente(){
        String datoscliente = String.format("%s %s (dui: %s)",
                this.nombre,this.apellido, this.dui);
        return datoscliente;
    }


}
