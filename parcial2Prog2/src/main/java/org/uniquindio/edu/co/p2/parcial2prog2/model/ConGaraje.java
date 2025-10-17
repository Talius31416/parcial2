package org.uniquindio.edu.co.p2.parcial2prog2.model;

public class ConGaraje extends InmuebleDecorator {
    private final int espacios;
    
    public ConGaraje(InmuebleComponent inmuebleDecorado, int espacios) {
        super(inmuebleDecorado);
        this.espacios = espacios;
    }
    
    @Override
    public long getPrecio() {
        return inmuebleDecorado.getPrecio() + (espacios * 15000000);
    }
    
    @Override
    public String getDescripcion() {
        return inmuebleDecorado.getDescripcion() + " + Garaje (" + espacios + " espacios)";
    }
}
