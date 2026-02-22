package ejemplo2;
import java.util.ArrayList;
import java.util.Collection;

public class Aplicacion2 {
    public static void main(String[] args) {
        //instancias de clase NumFraccionario
        NumFraccionario f0, f1, f2, f3, f4;
        NumFraccionario r1,r2,r3;

        int mcm, mcd;
        System.out.println("Operaciones con Fracciones");

        f0 = new NumFraccionario();
        f1 = new NumFraccionario(7,3);
        f2 = new NumFraccionario(4,2);
        f3 = new NumFraccionario(-168,210);
        f4 = new NumFraccionario(3);
        System.out.format("Las fracciones para las pruebas seran %s, %s, %s, %s y %s \n\n" , f0, f1, f2,f3, f4);

        mcm=f0.calcularMCM(630,1050);
        mcd=f0.calcularMCD(630,1050);
        System.out.format("El mcm de 630 y 1050 es  %d, el mcd es %d\n", mcd,mcm);

        mcm=f0.calcularMCM(f1, f2);
        mcd=f0.calcularMCD(f1, f2);
        System.out.format("El mcm de los denominadores de %s y %s es %d, el mcd es %d\n",f1, f2, mcd,mcm);
        System.out.format("La fraccion equivalente y simplificada es %s", f3);
        r1=f3.Simplificar();
        System.out.format("es %s\n", r1);

        System.out.format("La fraccion equivalente  simplificada de 300/270 es %s\n", f0.Simplificar(300,270));
        f0 = new NumFraccionario(-23, 125);
        System.out.format("El valor decimal de la fraccion %s es %.4f\n", f0, f0.aDecimal());
        System.out.println("El resultado de la fracción impropia es: "+f1);

        //demostrar array
        ArrayList<NumFraccionario> lista = new ArrayList<>();
        // Agregamos algunas fracciones
        lista.add(new NumFraccionario(7, 3));
        lista.add(new NumFraccionario(3, 4));
        lista.add(new NumFraccionario(5, 2));

        // Llamamos al método
        Aplicacion2.coleccion(lista);

        // Probamos con lista vacía
        ArrayList<NumFraccionario> listaVacia = new ArrayList<>();
        Aplicacion2.coleccion(listaVacia);



    }



    //metodo para recibir una coleccion
    public  static void coleccion(Collection<NumFraccionario> fracciones){
        if(fracciones.isEmpty()){
            System.out.println("Datos incompletos");
            return;
        }

        double suma = 0;

        System.out.println("Fracciones recibidas: ");
        for (NumFraccionario f : fracciones){
            System.out.println(f);

            suma += (double) f.getNumerador() / f.getDenominador();
        }
        System.out.println("La suma total de las fracciones es: " + suma);
    }


}
