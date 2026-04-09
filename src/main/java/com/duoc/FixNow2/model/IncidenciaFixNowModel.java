package com.duoc.FixNow2.model;

import java.util.Date;

public class IncidenciaFixNowModel {
    //Atributos
    private Long id;
    private String titulo;
    private String descripcion;
    private String estado;       //ABIERTA, EN_PROCESO,RESUELTA,CERRADA
    private String prioridad;    //BAJA, MEDIA, ALTA, CRITICA
    private String usuarioReportante;
    private Date fechaRegistro;

    public IncidenciaFixNowModel() {
    } /**
     *El constructor vacio es para que spring boot pueda convertirlo a JSON, un objeto
     */


    public IncidenciaFixNowModel(Long id, String titulo, String descripcion, String estado, String prioridad, String usuarioReportante, Date fechaRegistro) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.prioridad = prioridad;
        this.usuarioReportante = usuarioReportante;
        this.fechaRegistro = fechaRegistro;
    }

    /**
     * GET devuelve el valor y SET lo asigna
     */
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getUsuarioReportante() {
        return usuarioReportante;
    }

    public void setUsuarioReportante(String usuarioReportante) {
        this.usuarioReportante = usuarioReportante;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void add(IncidenciaFixNowModel incidencia) {
    }
}
