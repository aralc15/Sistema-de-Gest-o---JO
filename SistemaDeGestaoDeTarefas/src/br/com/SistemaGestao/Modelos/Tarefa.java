package br.com.SistemaGestao.Modelos;

import javax.swing.*;

public class Tarefa {

    private int id;
    private String descricao;
    private String titulo;
    boolean status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTitulo() {
        return titulo;
    }

    public String setTitulo(String titulo) {
        this.titulo = titulo;
        return titulo;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "TITULO : " + titulo + "\nDESCRICAO : " + descricao + "\nSTATUS : " + status + "\n";
    }



}
