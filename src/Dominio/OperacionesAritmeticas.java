package Dominio;

import java.util.Scanner;

public class OperacionesAritmeticas {
    double a,b;
public OperacionesAritmeticas(double num1,double num2) {
    this.a = num1;
    this.b = num2;
}

    public double suma(){
        return a+b;
    }

    public double resta() {
        return a - b;
    }
    public double multiplicar(){
        return a*b;
    }
    public double dividir(){
        if(b==0){
            return-1;
        }
        return a/b;
    }
}
