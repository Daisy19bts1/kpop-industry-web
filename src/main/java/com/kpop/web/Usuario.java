package com.kpop.web;

/**
 * Representa a un usuario/fan registrado.
 * NOTA: esta clase NO se guarda en una base de datos.
 * Los datos viven solo en memoria mientras el servidor esta encendido
 * (se guardan en una lista dentro de RegistroController).
 */
public class Usuario {

    private String nombre;
    private String email;
    private String grupoFavorito;

    public Usuario() {
    }

    public Usuario(String nombre, String email, String grupoFavorito) {
        this.nombre = nombre;
        this.email = email;
        this.grupoFavorito = grupoFavorito;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGrupoFavorito() {
        return grupoFavorito;
    }

    public void setGrupoFavorito(String grupoFavorito) {
        this.grupoFavorito = grupoFavorito;
    }
}
