package com.duoc.FixNow2.repository;

import com.duoc.FixNow2.model.IncidenciaFixNowModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository/** Marca esta clase como un repositorio para spring*/
public class IncidenciaRepo {

    //Almacenamiento :)
    private List<IncidenciaFixNowModel> incidencia = new ArrayList<>();
    private Long contadorId = 1L;  /** Auto incrementa el ID de cada nueva incidencia*/

    //Guardar :D
    public IncidenciaFixNowModel save(IncidenciaFixNowModel incidencia){
        incidencia.setId(contadorId++); /** Asigna un ID y luego suma 1 al contador*/
        incidencia.add(incidencia); /** esto agrega al ArrayList*/
        return incidencia;/** Devuelve el objeto con su ID*/
    }

    //Listar :O
    public List<IncidenciaFixNowModel>findAll(){
        return incidencia; /** Esto simplemente devuelve toda la lista*/
    }

    //Buscar por ID :p
    public Optional<IncidenciaFixNowModel> findById(Long id){ /** El Optional puede existir o no*/
        return incidencia.stream() /** stream hace que la lista se convierta en un flujo de datos */
                .filter(i -> i.getId().equals(id)) /** Aqui se filtra el que tenga ese ID  */
                .findFirst(); /** Esto finalmente devuelve lo que encuentra, tambien devuelve aun que este vacio*/
    }

    //Buscar por estado
    public List<IncidenciaFixNowModel> findByEstado(String estado){
        return incidencia.stream()
                .filter(i -> i.getEstado().equalsIgnoreCase(estado)) /** Esto ignora mayusculas o minusculas*/
                .toList();
    }

    //Eliminar por ID :^]
    public boolean deleteById(Long id){
        return incidencia.removeIf(i-> i.getId().equals(id)); /** True si elimina algo y False si no elimina algo */
    }

    //Actualizar
    public Optional<IncidenciaFixNowModel> update(Long id, IncidenciaFixNowModel nueva){
        return findById(id).map(existente ->{
            existente.setTitulo(nueva.getTitulo());
            existente.setDescripcion(nueva.getDescripcion());
            existente.setEstado(nueva.getEstado());
            existente.setPrioridad(nueva.getPrioridad());
            existente.setUsuarioReportante(nueva.getUsuarioReportante());
            existente.setFechaRegistro(nueva.getFechaRegistro());
            return existente; /** Devuelve el objeto ya actualizado */
        });
    }
}
