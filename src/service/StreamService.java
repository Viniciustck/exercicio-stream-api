package service;

import model.Empresa;
import model.Funcionario;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamService {

    // NOVO: Método para gerar a base de dados de teste
    public List<Empresa> gerarDadosDeTeste() {
        Funcionario f1 = new Funcionario("Vinicius", LocalDate.of(1980, 5, 10), 2500.0, "CLT");
        Funcionario f2 = new Funcionario("Ana", LocalDate.of(2005, 3, 15), 5000.0, "CLT");
        Funcionario f3 = new Funcionario("Carlos", LocalDate.of(1970, 1, 1), 2000.0, "PJ");

        Empresa empresa1 = new Empresa("Tecnologia Vini");
        empresa1.adicionarFuncionario(f1);
        empresa1.adicionarFuncionario(f2);
        empresa1.adicionarFuncionario(f3);

        return List.of(empresa1);
    }

    public List<Funcionario> filtrarFuncionariosPorAnoESalario(List<Empresa> empresas) {
        return empresas.stream()
                .flatMap(e -> e.getFuncionarios().stream())
                .filter(f -> {
                    int ano = f.getDataNascimento().getYear();
                    return ano >= 1975 && ano <= 1985;
                })
                .filter(f -> f.getSalario() <= 3000.0)
                .collect(Collectors.toList());
    }

    public int somarNumerosPares(List<Integer> numeros) {
        return numeros.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    public List<Double> buscarTop30SalariosCltNovos(List<Empresa> empresas) {
        LocalDate hoje = LocalDate.now();
        return empresas.stream()
                .flatMap(e -> e.getFuncionarios().stream())
                .filter(f -> "CLT".equalsIgnoreCase(f.getRegime()))
                .filter(f -> ChronoUnit.YEARS.between(f.getDataNascimento(), hoje) < 25)
                .map(Funcionario::getSalario)
                .sorted(Comparator.reverseOrder())
                .limit(30)
                .collect(Collectors.toList());
    }
}