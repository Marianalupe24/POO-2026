package ejemplo2;

import ejemplo2.interfaces.IComparable;
import ejemplo2.interfaces.INumero;

import java.util.Collection;

public class NumFraccionario implements INumero, IComparable {

    @Override
    public boolean EsMayorQue(IComparable valor) {
        return false;
    }

    @Override
    public INumero Sumarle(INumero valor) {
        return null;
    }


    private  int num;
    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    private int deno;
    public int getDeno() {
        return deno;
    }

    public void setDeno(int deno) {
        if (deno != 0){
            this.deno =deno;
        }
    }

    public int getNumerador() {
        return num;
    }

    public int getDenominador() {
        return deno;
    }

    //metodo constructor
     public NumFraccionario(){
        setNum(0);
        setDeno(1);
     }

    public NumFraccionario(int num, int deno){

        setDeno(1);
        setNum(num);
        setDeno(deno);
    }
    public NumFraccionario(int entero){
        setNum(entero);
        setDeno(1);
    }

    //Sobre escribir
    @Override
    public String toString(){
        if (deno ==1){
            return String.valueOf(num);
        }
        //verificar si es fraccion impropia
        if(Math.abs(num)>= Math.abs(deno)){
            int entero = num/deno;
            int residuo = Math.abs(num%deno);

            if (residuo == 0){
                return String.valueOf(entero);
            }
            return  entero + "(" + residuo + "/" + deno+")";
        }
        return num + "/" + deno;
    }



    //metodo para calcular maximo comun divisor
     public int calcularMCD (int a, int b){
        int temp;
        while (b != 0){
            temp = b;
            b = a%b;
            a = temp;
        }
        return a;
     }

    //metodo para calcular minimo comun divisor
     public int calcularMCM(int a, int b){
        int mcm;
        if(a == 0 || b ==0){
            return  0;
        }
        mcm = (a * b)/ calcularMCD(a,b);
        return mcm;
     }

     public int calcularMCM(NumFraccionario a, NumFraccionario b){
        return  calcularMCM(a.getDeno(), b.getDeno());

     }
     public int calcularMCD(NumFraccionario a, NumFraccionario b){
        return calcularMCD(a.getDeno(), b.getDeno());
     }

     public NumFraccionario Simplificar(){
        int mcd = calcularMCD(getNum(), getDeno());
        setNum(getNum()/mcd);
        setDeno(getDeno()/mcd);

        return  new NumFraccionario(getNum(), getDeno());
     }

     //sobrecarga

    public NumFraccionario Simplificar(int num, int deno){
        NumFraccionario r = new NumFraccionario();
        int mcd = calcularMCD(num, deno);

        r.setNum(num/mcd);
        r.setDeno(deno/mcd);
        return r;
    }
    private boolean EsNegativa(){
        //retorna true si numerador de fraccion interna es negativa
        if(this.getNum()<0) return true;
        return false;
    }
    public double aDecimal(){
        //retorna valor de cociente de dividir numerador y denominador
        return (double)this.getNum()/(double)this.getDeno();
    }






}
