package org.uniquindio.edu.co.p2.parcial2prog2.model;

public  class Inmueble{
    private TipoInmueble tipoInmueble;
    private String ciudad;
    private int habitaciones;
    private int numeroDePisos;
    private long precio;
    private String id;

    public Inmueble(Builder builder){
        this.tipoInmueble = builder.tipoInmueble;
        this.ciudad = builder.ciudad;
        this.habitaciones = builder.habitaciones;
        this.numeroDePisos = builder.numeroDePisos;
        this.precio = builder.precio;
        this.id = builder.id;
    }
    public long getPrecio() {
        return precio;
    }
    public String getId() {
        return id;
    }
    public String getCiudad() {
        return ciudad;
    }
    public int getHabitaciones() {
        return habitaciones;
    }
    public int getNumeroDePisos() {
        return numeroDePisos;
    }
    public String getTipoInmueble() {
        return tipoInmueble.toString();
    }

    //Se usa el patron creacional builder

    public static class Builder{
        private TipoInmueble tipoInmueble;
        private String ciudad;
        private int habitaciones;
        private int numeroDePisos;
        private long precio;
        private String id;
        public Builder tipoInmueble(TipoInmueble tipoInmueble){
            this.tipoInmueble = tipoInmueble;
            return this;
        }

        public Builder ciudad(String ciudad){
            this.ciudad = ciudad;
            return this;
        }

        public Builder habitaciones(int habitaciones){
            this.habitaciones = habitaciones;
            return this;
        }

        public Builder numeroDePisos(int numeroDePisos){
            this.numeroDePisos = numeroDePisos;
            return this;
        }

        public Builder precio(long precio){
            this.precio = precio;
            return this;
        }

        public Builder id(String id){
            this.id = id;
            return this;
        }

        public Inmueble build(){
            return new Inmueble(this);
        }
    }
}
