package model;

import java.time.LocalDate;

public class Funcionario {

    private String nome;
    private LocalDate dataNascimento; // Adicionado private para manter o padrão
    private Double salario;
    private String regime;

    // Construtor padrão
    public Funcionario(String nome, LocalDate dataNascimento, Double salario, String regime) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.salario = salario;
        this.regime = regime;
    }

    // Getters
    public String getNome() { return nome; }

    public LocalDate getDataNascimento() { return dataNascimento; }

    public Double getSalario() { return salario; }

    public String getRegime() { return regime; }

    // ToString para facilitar a visualização dos resultados no console
    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + nome + '\'' +
                ", salario=" + salario +
                ", regime='" + regime + '\'' +
                '}';
    }
}