package Dominio;

public class OperacionesLogaritmicas {
    double n,base;

    public OperacionesLogaritmicas(double n){
        this.n = n;
    }

    public OperacionesLogaritmicas(double n, double base){
        this. n = n;
        this. base = base;
    }

    public double LogBase10(){
        return Math.log10(n);
    }

    public double LogNatural(){
        return Math.log(n);
    }

    public double LogBaseN(){
        return Math.log(n)/ Math.log(base);
    }
}
