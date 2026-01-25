package Servicio.impl;
import Dominio.OperacionesAritmeticas;
import Servicio.interfaz.IAritmeticoServicio;

public class AritmeticoServicioImpl implements IAritmeticoServicio{

    @Override
    public double suma(double a, double b) {
        return new OperacionesAritmeticas(a,b).suma();
    }

    @Override
    public double resta(double a, double b) {
        return new OperacionesAritmeticas(a,b).resta();
    }

    @Override
    public double multiplicar(double a, double b) {
        return new OperacionesAritmeticas(a,b).multiplicar();
    }

    @Override
    public double dividir(double a, double b) {
        return new OperacionesAritmeticas(a,b).dividir();
    }
}