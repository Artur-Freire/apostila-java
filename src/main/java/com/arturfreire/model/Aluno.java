package com.arturfreire.model;

import java.lang.Double;
import java.util.Objects;

public class Aluno {
    private int id;
    private String nome;
    private String turma;
    private Double nota;

    public Aluno() {}

    public Aluno(int id, String nome, String turma, Double nota) {
        this.id = id;
        this.nome = nome;
        this.turma = turma;
        this.nota = nota;
    }

    public int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Aluno aluno = (Aluno) o;
        return id == aluno.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Aluno{ " +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", turma='" + turma + '\'' +
                ", nota=" + nota +
                '}';
    }
}
