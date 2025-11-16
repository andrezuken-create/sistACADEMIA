/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Modelo (POJO) que representa a entidade FichaTreino.
 * RNF02: Classe Java "pura".
 * RF05: Módulo de Fichas de Treino.
 */
public class FichaTreino {
    
    private int id;
    private int alunoId;
    private String diaSemana;
    private String agrupamentoMuscular;
    private String exercicio;
    private String series;
    private String repeticoes;
    private String observacao;
    
    // Campo extra (não está no DB) para mostrar o nome do aluno
    private String nomeAluno; 

    // Construtores
    public FichaTreino() {
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(int alunoId) {
        this.alunoId = alunoId;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public String getAgrupamentoMuscular() {
        return agrupamentoMuscular;
    }

    public void setAgrupamentoMuscular(String agrupamentoMuscular) {
        this.agrupamentoMuscular = agrupamentoMuscular;
    }

    public String getExercicio() {
        return exercicio;
    }

    public void setExercicio(String exercicio) {
        this.exercicio = exercicio;
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(String repeticoes) {
        this.repeticoes = repeticoes;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }
}