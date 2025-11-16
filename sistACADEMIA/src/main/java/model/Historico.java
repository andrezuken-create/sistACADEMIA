/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;

/**
 * Modelo (POJO) que representa a entidade Historico.
 * RNF02: Classe Java "pura".
 * RF06: Módulo de Histórico.
 */
public class Historico {
    
    private int id;
    private int alunoId;
    private int usuarioId; // Pode ser 0 ou null se não for rastreado
    private String descricao;
    private Timestamp dataHora;
    
    // Campos extras (não estão no DB) para exibição
    private String nomeAluno;
    private String nomeUsuario;

    // Construtores
    public Historico() {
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

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Timestamp getDataHora() {
        return dataHora;
    }

    public void setDataHora(Timestamp dataHora) {
        this.dataHora = dataHora;
    }

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }
    
    /**
     * Método auxiliar para formatar a data/hora para exibição amigável.
     * @return Data e hora formatadas (ex: 10/10/2023 14:30)
     */
    public String getDataHoraFormatada() {
        if (dataHora != null) {
            return new SimpleDateFormat("dd/MM/yyyy HH:mm").format(dataHora);
        }
        return "N/A";
    }
}
