package com.duoc.FixNow2.controller;
import com.duoc.FixNow2.model.IncidenciaFixNowModel;
import com.duoc.FixNow2.service.IncidenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController /** Combina el @Controller y el @ResponseBody para que responda JSON*/
@RequestMapping("/api/v1/incidencias") /** URL base para los endpoints de esta clase*/
public class IncidenciaController {
    @Autowired /** Spring se encarga de insertar el Servce automaticamente*/
    private IncidenciaService service;

    //Post Crear
    @PostMapping /** Esto responde al POST /api/v1/incidencias */
    public ResponseEntity<?> crear(@RequestBody IncidenciaFixNowModel incidencia){ /** El RequestBody se encarga de convertir el JSON recibido en un objeto Java*/
        try{
            IncidenciaFixNowModel nueva = service.crear(incidencia);
            return ResponseEntity.status(HttpStatus.CREATED).body(nueva); /** 201 created + el objeto creado*/
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    //GET listar Todos
    @GetMapping /** Esto responde a GET /api/v1/incidencias*/
    public ResponseEntity<List<IncidenciaFixNowModel>> listarTodos(){
        return ResponseEntity.ok(service.listarTodos()); /** devuelve 200 OK mas la lista completa */
    }

    //GET buscar por ID
    @GetMapping("/{id}") /** Esto responde a GET /api/v1/incidencias/1*/
    public ResponseEntity<?> buscarPorId(@PathVariable Long id){ /** PathVariable toma el ID de la URL*/
        try{
            return ResponseEntity.ok(service.buscarPorId(id)); /** Devuelve 200 OK mas el objeto encontrado*/
        }catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    //GET Buscar por estado
    @GetMapping("/estado/{estado}") /** Esto responde a GET /api/v1/incidencias/estado/ACTIVO*/
    public ResponseEntity<?> buscarPorEstado(@PathVariable String estado){
        try{
            return ResponseEntity.ok(service.buscarPorEstado(estado));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    //PUT Actualizar
    @PutMapping("/{id}") /** Esto responde a PUT /api/v1/incidencias/1*/
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody IncidenciaFixNowModel incidencia){
        try{
            return ResponseEntity.ok(service.actualzar(id,incidencia)); /** Retorna 200 OK mas el objeto actualizado*/
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    @DeleteMapping ("/{id}") /** Responde a DELETE /api/v1/incidencias/1*/
    public ResponseEntity<?> eliminar(@PathVariable Long id){
        try{
            service.eliminar(id);
            return ResponseEntity.ok("Incidencia eliminada correctamente!"); /** 200 OK mas el mensaje de texto*/
        }catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
