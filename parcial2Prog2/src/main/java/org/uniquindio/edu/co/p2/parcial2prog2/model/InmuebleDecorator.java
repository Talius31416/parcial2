package org.uniquindio.edu.co.p2.parcial2prog2.model;

public abstract class InmuebleDecorator implements InmuebleComponent{
    protected InmuebleComponent inmuebleDecorado;

    public InmuebleDecorator(InmuebleComponent inmuebleDecorado) {
        this.inmuebleDecorado = inmuebleDecorado;
    }

    @Override
    public long getPrecio() {
        return inmuebleDecorado.getPrecio();
    }

    @Override
    public String getDescripcion() {
        return inmuebleDecorado.getDescripcion();
    }

    @Override
    public String getId() {
        return inmuebleDecorado.getId();
    }

    @Override
    public String getCiudad() {
        return inmuebleDecorado.getCiudad();
    }

    @Override
    public int getHabitaciones() {
        return inmuebleDecorado.getHabitaciones();
    }

    @Override
    public int getNumeroDePisos() {
        return inmuebleDecorado.getNumeroDePisos();
    }
}
