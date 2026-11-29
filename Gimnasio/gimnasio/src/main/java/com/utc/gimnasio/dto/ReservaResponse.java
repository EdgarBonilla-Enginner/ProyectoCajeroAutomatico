
package com.utc.gimnasio.dto;

public class ReservaResponse {

    private String mensaje;
    private String nombreClase;
    private String horario;
    private String carnetSocio;
    private String membresia;
    private double precioFinal;
    private int cuposRestantes;

    public ReservaResponse() {
    }

    private ReservaResponse(Builder builder) {
        this.mensaje = builder.mensaje;
        this.nombreClase = builder.nombreClase;
        this.horario = builder.horario;
        this.carnetSocio = builder.carnetSocio;
        this.membresia = builder.membresia;
        this.precioFinal = builder.precioFinal;
        this.cuposRestantes = builder.cuposRestantes;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getNombreClase() {
        return nombreClase;
    }

    public String getHorario() {
        return horario;
    }

    public String getCarnetSocio() {
        return carnetSocio;
    }

    public String getMembresia() {
        return membresia;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }

    public int getCuposRestantes() {
        return cuposRestantes;
    }

    public double getCosto() {
        return precioFinal;
    }

    public static class Builder {

        private String mensaje;
        private String nombreClase;
        private String horario;
        private String carnetSocio;
        private String membresia;
        private double precioFinal;
        private int cuposRestantes;

        public Builder mensaje(String mensaje) {
            this.mensaje = mensaje;
            return this;
        }

        public Builder nombreClase(String nombreClase) {
            this.nombreClase = nombreClase;
            return this;
        }

        public Builder horario(String horario) {
            this.horario = horario;
            return this;
        }

        public Builder carnetSocio(String carnetSocio) {
            this.carnetSocio = carnetSocio;
            return this;
        }

        public Builder membresia(String membresia) {
            this.membresia = membresia;
            return this;
        }

        public Builder precioFinal(double precioFinal) {
            this.precioFinal = precioFinal;
            return this;
        }

        public Builder cuposRestantes(int cuposRestantes) {
            this.cuposRestantes = cuposRestantes;
            return this;
        }

        public Builder costo(double costo) {
            this.precioFinal = costo;
            return this;
        }

        public ReservaResponse build() {
            return new ReservaResponse(this);
        }
    }
}
