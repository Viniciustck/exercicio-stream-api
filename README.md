# Desafio Stream API - EBAC 

Este repositório contém a resolução do exercício prático sobre **Programação Funcional** e **Java Stream API**. O objetivo foi aplicar filtros, transformações e agregações em coleções de dados de forma eficiente e legível.

##  Requisitos da Atividade
O sistema processa dados de empresas e funcionários para atender aos seguintes critérios:
1. **Filtro por Ano e Salário**: Localiza funcionários nascidos entre 1975 e 1985 com salário menor ou igual a R$ 3.000,00.
2. **Soma de Pares**: Método que recebe uma lista de números e retorna a soma apenas dos valores pares.
3. **Top 30 Salários CLT**: Retorna os 30 maiores salários de funcionários sob regime CLT com menos de 25 anos.

## 🏗 Estrutura e Arquitetura
O projeto foi organizado em camadas para garantir a separação de responsabilidades, facilitando a manutenção e testes futuros:

* **`model`**: Classes de entidade (`Empresa` e `Funcionario`) com atributos privados e encapsulamento.
* **`service`**: Classe `StreamService` que centraliza toda a lógica da Stream API e a geração de dados de teste (Data Seeding).
* **`app`**: Classe `Application` que atua como ponto de entrada, orquestrando as chamadas e exibindo os resultados.

## 🛠️ Tecnologias
* **Java 17+**
* **Stream API** (`filter`, `flatMap`, `mapToInt`, `sorted`, `limit`)
* **Java Time API** (`LocalDate`, `ChronoUnit`)

