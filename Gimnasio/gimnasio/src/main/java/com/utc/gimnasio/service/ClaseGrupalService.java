
package com.utc.gimnasio.service;

import org.springframework.stereotype.Service;

import com.utc.gimnasio.repository.ClaseGrupalRepository;
import com.utc.gimnasio.factory.ClaseGrupalFactory;
import com.utc.gimnasio.model.ClaseGrupal;
import com.utc.gimnasio.dto.ClaseGrupalDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClaseGrupalService {

    private final ClaseGrupalRepository claseRepository;
    private final ClaseGrupalFactory claseFactory;

    public ClaseGrupalService(
            ClaseGrupalRepository claseRepository,
            ClaseGrupalFactory claseFactory) {

        this.claseRepository = claseRepository;
        this.claseFactory = claseFactory;
    }

    // Crear una clase
    public ClaseGrupal crearClase(ClaseGrupalDTO dto) {

        validarCupo(dto.getCupoMaximo());

        ClaseGrupal clase = claseFactory.crear(dto);

        return claseRepository.save(clase);
    }

    // Listar todas las clases
    public List<ClaseGrupal> listarClases() {

        return claseRepository.findAll();
    }

    // Listar clases disponibles utilizando Streams
    public List<ClaseGrupal> listarClasesDisponibles() {

        return claseRepository.findAll().stream()
                .filter(clase ->
                        clase.getSociosInscritos().size()
                                < clase.getCupoMaximo())
                .collect(Collectors.toList());
    }

    // Obtener las tres clases más llenas
    public List<ClaseGrupal> listarTopClases() {

        return claseRepository.findAll().stream()
                .sorted((clase1, clase2) ->
                        Double.compare(
                                calcularPorcentajeOcupacion(clase2),
                                calcularPorcentajeOcupacion(clase1)))
                .limit(3)
                .collect(Collectors.toList());
    }

    // Buscar una clase por ID
    public ClaseGrupal buscarPorId(String id) {

        return claseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("La clase no ha sido encontrada"));
    }

    // Actualizar una clase conservando sus reservas
    public ClaseGrupal actualizarClase(
            String id,
            ClaseGrupalDTO dto) {

        ClaseGrupal claseExistente = buscarPorId(id);

        validarCupo(dto.getCupoMaximo());

        int inscritos = claseExistente.getSociosInscritos().size();

        if (dto.getCupoMaximo() < inscritos) {
            throw new IllegalArgumentException(
                    "El nuevo cupo no puede ser menor a los socios inscritos");
        }

        // La Factory valida el tipo y establece la duración
        ClaseGrupal claseActualizada = claseFactory.crear(dto);

        // Actualizar los datos sin perder los socios inscritos
        claseExistente.setNombre(claseActualizada.getNombre());
        claseExistente.setTipo(claseActualizada.getTipo());
        claseExistente.setInstructor(claseActualizada.getInstructor());
        claseExistente.setHorario(claseActualizada.getHorario());
        claseExistente.setCupoMaximo(claseActualizada.getCupoMaximo());
        claseExistente.setDuracionMinutos(
                claseActualizada.getDuracionMinutos());

        return claseRepository.save(claseExistente);
    }

    // Eliminar una clase
    public void eliminarClase(String id) {

        ClaseGrupal clase = buscarPorId(id);

        if (!clase.getSociosInscritos().isEmpty()) {
            throw new IllegalStateException(
                    "No se puede eliminar una clase con reservas activas");
        }

        claseRepository.delete(clase);
    }

    // Validar el cupo máximo
    private void validarCupo(Integer cupo) {

        if (cupo == null || cupo < 1 || cupo > 30) {
            throw new IllegalArgumentException(
                    "El cupo debe estar entre 1 y 30 personas");
        }
    }

    // Calcular porcentaje de ocupación
    private double calcularPorcentajeOcupacion(ClaseGrupal clase) {

        if (clase.getCupoMaximo() == null ||
                clase.getCupoMaximo() <= 0) {
            return 0.0;
        }

        return clase.getSociosInscritos().size()
                * 100.0 / clase.getCupoMaximo();
    }

    // Calcular ocupación promedio
    public double ocupacionPromedio() {

        return claseRepository.findAll().stream()
                .mapToDouble(this::calcularPorcentajeOcupacion)
                .average()
                .orElse(0.0);
    }

    // Contar clases por tipo
    public long contarPorTipo(String tipo) {

        return claseRepository.findAll().stream()
                .filter(clase ->
                        clase.getTipo().equalsIgnoreCase(tipo))
                .count();
    }

    // Obtener nombres de instructores sin repetir
    public List<String> nombresInstructores() {

        return claseRepository.findAll().stream()
                .map(ClaseGrupal::getInstructor)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
