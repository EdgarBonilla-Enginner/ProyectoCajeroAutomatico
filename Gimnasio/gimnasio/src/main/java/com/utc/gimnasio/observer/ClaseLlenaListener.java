package com.utc.gimnasio.observer;

import com.utc.gimnasio.model.ClaseGrupal;

public interface ClaseLlenaListener { //Es una regla que otra clase debe de cumplir
    void notificarClaseLlena(ClaseGrupal clase);
    //notificarClaseLlena: método que se ejecuta cuando la clase se llene.
    //ClaseGrupal clase: Envía los datos de la clase que alcanzo su capacidad.
}
