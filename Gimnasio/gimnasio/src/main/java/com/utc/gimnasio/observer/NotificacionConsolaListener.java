package com.utc.gimnasio.observer;

import org.springframework.stereotype.Component;

import com.utc.gimnasio.model.ClaseGrupal;

@Component 
public class NotificacionConsolaListener implements ClaseLlenaListener {
    @Override 
    public void notificarClaseLlena(ClaseGrupal clase){

        System.out.println(
            "La clase " + clase.getNombre() +
            "alcanzo su cupo máximo"
        );
    }

}
