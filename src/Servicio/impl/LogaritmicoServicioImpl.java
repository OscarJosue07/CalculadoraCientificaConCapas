package Servicio.impl;
import Dominio.OperacionesAritmeticas;
import Dominio.OperacionesLogaritmicas;
import Servicio.interfaz.ILogaritmicoServicio;

public class LogaritmicoServicioImpl implements ILogaritmicoServicio {

    @Override
    public double LogBase10(double a) {
        return new OperacionesLogaritmicas(a).LogBase10();
    }

    @Override
    public double LogNatural(double a) {
        return new OperacionesLogaritmicas(a).LogNatural();
    }

    @Override
    public double LogBaseN(double a, double base) {
        return new OperacionesLogaritmicas(a,base).LogBaseN ();
    }
}
