package com.gestaoEscolar.GestaoEscolar.MODEL;

public class Curso{
    private int id;
    private String nome;
    private String codigo;

    public Curso(int id, String nomeCurso, String codigoCurso) {
        this.id = id;
        this.nome = nome;
       this.codigo = codigo;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
