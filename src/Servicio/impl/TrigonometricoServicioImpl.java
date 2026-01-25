package Servicio.impl;

import Dominio.OperacionesTrigonometricas;
import Servicio.interfaz.ITrigonometricoServicio;

public class TrigonometricoServicioImpl implements ITrigonometricoServicio {

    @Override
    public double Seno(double angulo) {
        return new OperacionesTrigonometricas(angulo).Seno();
    }

    @Override
    public double Coseno(double angulo) {
        return new OperacionesTrigonometricas(angulo).Coseno();
    }

    @Override
    public double Tangente(double angulo) {
        return new OperacionesTrigonometricas(angulo).Tangente();
    }

    @Override
    public double Secante(double angulo) {
        return new OperacionesTrigonometricas(angulo).Secante();
    }

    @Override
    public double Cotangente(double angulo) {
        return new OperacionesTrigonometricas(angulo).Cotangente();
    }
}

