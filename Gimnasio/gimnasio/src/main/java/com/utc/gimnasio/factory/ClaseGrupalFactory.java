
package com.utc.gimnasio.factory;

import org.springframework.stereotype.Component;

import com.utc.gimnasio.model.ClaseGrupal;
import com.utc.gimnasio.dto.ClaseGrupalDTO;
import com.utc.gimnasio.exception.TipoClaseInvalidoException;

@Component
public class ClaseGrupalFactory {

    private static final int DURACION_YOGA = 60;
    private static final int DURACION_SPINNING = 45;
    private static final int DURACION_CROSSFIT = 50;

    public ClaseGrupal crear(ClaseGrupalDTO dto) {

        String tipo = dto.getTipo().trim().toUpperCase();

        ClaseGrupal clase = new ClaseGrupal();

        clase.setNombre(dto.getNombre());
        clase.setTipo(tipo);
        clase.setInstructor(dto.getInstructor());
        clase.setHorario(dto.getHorario());
        clase.setCupoMaximo(dto.getCupoMaximo());

        switch (tipo) {

            case "YOGA":
                clase.setDuracionMinutos(DURACION_YOGA);
                break;

            case "SPINNING":
                clase.setDuracionMinutos(DURACION_SPINNING);
                break;

            case "CROSSFIT":
                clase.setDuracionMinutos(DURACION_CROSSFIT);
                break;

            default:
                throw new TipoClaseInvalidoException(
                    "Tipo de clase no válido: " + tipo
                );
        }

        return clase;
    }
}
