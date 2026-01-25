package Dominio;

public class OperacionesTrigonometricas {
    double angulo;

    public OperacionesTrigonometricas(double angulo){
        this. angulo = Math.toRadians(angulo);
    }

    public double Seno(){
        return Math.sin(angulo);
    }

    public double Coseno(){
        return Math.cos(angulo);
    }

    public double Tangente(){
        return Math.tan(angulo);
    }

    public double Secante(){
        return 1 / Math.cos(angulo);
    }

    public double Cotangente(){
        return 1 / Math.tan(angulo);
    }
}
