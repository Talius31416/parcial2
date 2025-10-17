// Decoradores concretos
package org.uniquindio.edu.co.p2.parcial2prog2.model;

public class ConPiscina extends InmuebleDecorator {
    
    public ConPiscina(InmuebleComponent inmuebleDecorado) {
        super(inmuebleDecorado);
    }
    
    @Override
    public long getPrecio() {
        return inmuebleDecorado.getPrecio() + 50000000;
    }
    
    @Override
    public String getDescripcion() {
        return inmuebleDecorado.getDescripcion() + " + Piscina";
    }
}
