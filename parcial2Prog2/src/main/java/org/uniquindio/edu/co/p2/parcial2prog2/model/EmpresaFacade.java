package org.uniquindio.edu.co.p2.parcial2prog2.model;

//Clase con el patron estructural Facade que sirve como mediador de métodos más grandes

public class EmpresaFacade {
    private DataBase dataBase;

    public EmpresaFacade(){
        this.dataBase = DataBase.getInstance();
    }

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
}
