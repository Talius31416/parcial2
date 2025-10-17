package org.uniquindio.edu.co.p2.parcial2prog2.model;

public class InmuebleBase implements InmuebleComponent{
    private final Inmueble inmueble;

    public InmuebleBase(Inmueble inmueble) {
        this.inmueble = inmueble;
    }

    @Override
    public long getPrecio() {
        return inmueble.getPrecio();
    }

    @Override
    public String getDescripcion() {
        return inmueble.getTipoInmueble()+" en " + inmueble.getCiudad();
    }

    @Override
    public String getId() {
        return inmueble.getId();
    }

    @Override
    public String getCiudad() {
        return inmueble.getCiudad();
    }

    @Override
    public int getHabitaciones() {
        return inmueble.getHabitaciones();
    }

    @Override
    public int getNumeroDePisos() {
        return inmueble.getNumeroDePisos();
    }
}
