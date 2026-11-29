
package com.utc.gimnasio.dto;

public class ReservaRequest {

    private String claseId;
    private String carnet;

    public ReservaRequest() {
    }

    public String getClaseId() {
        return claseId;
    }

    public void setClaseId(String claseId) {
        this.claseId = claseId;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }
}
