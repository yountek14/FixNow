package com.duoc.FixNow2.service;

import com.duoc.FixNow2.model.IncidenciaFixNowModel;
import com.duoc.FixNow2.repository.IncidenciaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service /** Esto marca la clase como servicio para Spring*/
public class IncidenciaService {

    @Autowired /** Spring inserta el repository  automaticamente*/
    private IncidenciaRepo repo; /** Spring se encarga de generar el nuevo repository*/

    //Crear
    public IncidenciaFixNowModel crear(IncidenciaFixNowModel incidencia) {
        if (incidencia.getTitulo() == null || incidencia.getTitulo().isBlank()) { /** null es por si no viene el campo en el JSON  y el isBlank por si solo hay espacios o vacios*/
            throw new IllegalArgumentException("El campo titulo no puede estar vacio"); /** aqui se lanza la exepcion mas el mensaje y deberia devolver 400 */
        }
        if (incidencia.getDescripcion() == null || incidencia.getDescripcion().isBlank()) {
            throw new IllegalArgumentException("El campo de descripcion no puede estar vacio");
        }
        if (incidencia.getEstado() == null || incidencia.getEstado().isBlank()) {
            throw new IllegalArgumentException("Valor de estado no valido");
        }
        if (incidencia.getPrioridad() == null || incidencia.getPrioridad().isBlank()) {
            throw new IllegalArgumentException("El campo de prioridad no puede estar vacia");
        }
        if (incidencia.getUsuarioReportante() == null || incidencia.getUsuarioReportante().isBlank()) {
            throw new IllegalArgumentException("El campo del usuario reportante no puede estar vacio");
        }
        return repo.save(incidencia); /** Si logra pasar todas las validaciones, lo guarda*/
    }

    //Listar todos
    public List<IncidenciaFixNowModel> listarTodos() {
        return repo.findAll(); /** Sin las validaciones simplemente devuelve todo*/
    }

    //Buscar por id
    public IncidenciaFixNowModel buscarPorId(Long id) {
        return repo.findById(id) /** Esto simplemente busca el Repo*/
                .orElseThrow(() -> new RuntimeException("Incidencia no encontrada con ID: " + id)); /** Y si no lo encuentra,lanza una exepcion*/
    }

    //Buscar por estado
    public List<IncidenciaFixNowModel> buscarPorEstado(String estado) {
        List<String> estadosValidos = List.of("ABIERTA", "EN_PROCESO", "RESUELTA", "CERRADA");
        if (!estadosValidos.contains(estado.toUpperCase())) { /**  Esto valida que el estado sea permitido*/
            throw new IllegalArgumentException("Estado invalido! Valores: ABIERTA, EN_PROCESO, RESUELTA, CERRADA");
        }
        return repo.findByEstado(estado);
    }

    //Actualizar
    public IncidenciaFixNowModel actualzar(Long id, IncidenciaFixNowModel nueva) {
        if (nueva.getTitulo() == null || nueva.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El campo titulo no puede estar vacio");
        }
        if (nueva.getDescripcion() == null || nueva.getDescripcion().isBlank()) {
            throw new IllegalArgumentException("El campo de descripcion no puede estar vacio");
        }
        if (nueva.getEstado() == null || nueva.getEstado().isBlank()) {
            throw new IllegalArgumentException("Valor de estado no valido");
        }
        if (nueva.getPrioridad() == null || nueva.getPrioridad().isBlank()) {
            throw new IllegalArgumentException("El campo de prioridad no puede estar vacia");
        }
        if (nueva.getUsuarioReportante() == null || nueva.getUsuarioReportante().isBlank()) {
            throw new IllegalArgumentException("El campo del usuario reportante no puede estar vacio");
        }
        return repo.update(id, nueva)
                .orElseThrow(() -> new RuntimeException("Incidencia no encontrada con ID:" + id)); /** Si el ID no existe, 404*/
    }

    //Eliminar
    public void eliminar(long id){
        boolean eliminado = repo.deleteById(id);
        if(!eliminado){ /** Si no existia ese ID lanza una exepcion*/
            throw new IllegalArgumentException("Incidencia no encontrada con ID:" + id);
        }
    }
}
