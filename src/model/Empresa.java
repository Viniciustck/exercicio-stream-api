package model;

import java.util.ArrayList;
import java.util.List;

public class Empresa {

    private String nome;
    private List<Funcionario> funcionarios; // Adicionado private

    // Construtor
    public Empresa(String nome) {
        this.nome = nome;
        this.funcionarios = new ArrayList<>(); // Inicializa a lista para evitar NullPointerException
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    // Método utilitário para adicionar um funcionário por vez
    public void adicionarFuncionario(Funcionario funcionario) {
        this.funcionarios.add(funcionario);
    }
}