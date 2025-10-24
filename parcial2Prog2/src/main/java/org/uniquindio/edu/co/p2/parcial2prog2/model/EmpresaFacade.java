package org.uniquindio.edu.co.p2.parcial2prog2.model;

//Clase con el patron estructural Facade que sirve como mediador de métodos más grandes

public class EmpresaFacade {
    private DataBase dataBase;

    public EmpresaFacade(){
        this.dataBase = DataBase.getInstance();
    }

    // Métodos de consola existentes
    public void crearInmueble(){
        this.dataBase.createInmueble();
    }
    public void listarInmueble(){
        this.dataBase.readInmueble();
    }
    public void actualizarInmueble(String id){
        this.dataBase.updateInmueble(id);
    }
    public void eliminarInmueble(String id){
        this.dataBase.deleteInmueble(id);
    }

    // Métodos para UI
    public java.util.List<InmuebleComponent> obtenerInmuebles(){
        return this.dataBase.getListaInmuebles();
    }

    public void crearInmueble(Inmueble base, boolean piscina, Integer garajes){
        this.dataBase.createInmueble(base, piscina, garajes);
    }

    public void actualizarInmueble(String id, Inmueble base, boolean piscina, Integer garajes){
        this.dataBase.updateInmueble(id, base, piscina, garajes);
    }
}
