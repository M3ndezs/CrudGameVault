
package br.ulbra.Model;

import br.ulbra.Model.Usuario;


public class Jogo {
    private int id;
    public String titulo;
    public String genero;
    public String plataforma;
    private double nota;
    private String comentario;
    private Usuario usuario;

    public Jogo() {
    }

    public Jogo(int id, String titulo, String genero, String plataforma, double nota, String comentario, Usuario usuario) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.nota = nota;
        this.comentario = comentario;
        this.usuario = usuario;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public double getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    @Override
    public String toString() {
        return "Jogo{" + "id=" + id + ", titulo=" + titulo + ", genero=" + genero + ", plataforma=" + plataforma + ", nota=" + nota + ", comentario=" + comentario + '}';
    }
    
       public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
