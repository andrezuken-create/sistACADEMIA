/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Modelo (POJO) que representa a entidade Aluno.
 * RNF02: Classe Java "pura".
 * RF03: Módulo de Gestão de Alunos.
 */
public class Aluno {
    
    private int id;
    private String nome;
    private int idade;
    private double peso;
    private double altura;
    private String endereco;
    private String email;
    private String telefone;
    private String telefoneEmergencia;
    private int frequenciaSemanal;

    // Construtores
    public Aluno() {
    }

    public Aluno(int id, String nome, int idade, double peso, double altura, String endereco, String email, String telefone, String telefoneEmergencia, int frequenciaSemanal) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
        this.endereco = endereco;
        this.email = email;
        this.telefone = telefone;
        this.telefoneEmergencia = telefoneEmergencia;
        this.frequenciaSemanal = frequenciaSemanal;
    }
    
    // Getters e Setters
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

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getTelefoneEmergencia() {
        return telefoneEmergencia;
    }

    public void setTelefoneEmergencia(String telefoneEmergencia) {
        this.telefoneEmergencia = telefoneEmergencia;
    }

    public int getFrequenciaSemanal() {
        return frequenciaSemanal;
    }

    public void setFrequenciaSemanal(int frequenciaSemanal) {
        this.frequenciaSemanal = frequenciaSemanal;
    }
}
