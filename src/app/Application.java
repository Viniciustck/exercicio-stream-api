package app;

import model.Empresa;
import service.StreamService;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        StreamService service = new StreamService();

        List<Empresa> empresas = service.gerarDadosDeTeste();
        List<Integer> numeros = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);


        System.out.println("RESULTADOS DOS EXERCÍCIOS");
        System.out.println();

        System.out.println("Soma Pares: " + service.somarNumerosPares(numeros));

        System.out.println("\nFiltro 1975-1985 (Salário <= 3000):");
        service.filtrarFuncionariosPorAnoESalario(empresas).forEach(System.out::println);

        System.out.println("\nTop 30 Salários CLT (< 25 anos):");
        service.buscarTop30SalariosCltNovos(empresas).forEach(s -> System.out.println("R$ " + s));
    }
}