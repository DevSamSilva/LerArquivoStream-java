package app;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import model.Funcionario;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o caminho do arquivo: ");
        String caminho = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            List<Funcionario> funcionarios = new ArrayList<>();

            String linha = br.readLine();
            while (linha != null) {
                String[] campo = linha.split(",");
                funcionarios.add(new Funcionario(campo[0], campo[1], Double.parseDouble(campo[2])));

                linha = br.readLine();
            }

            System.out.println("Digite o salario: ");
            double salario = sc.nextDouble();

            List<String> email = funcionarios.stream()
                    .filter(p1 -> p1.getSalario() > salario)
                    .map(p1 -> p1.getEmail())
                    .sorted((p1, p2) -> p1.toUpperCase().compareTo(p2.toUpperCase()))
                    .collect(Collectors.toList());

            email.forEach(System.out::println);

            Double somaSalarioM = funcionarios.stream()
                    .filter(p1 -> p1.getNome().charAt(0) == 'M')
                    .map(p1 -> p1.getSalario())
                    .reduce(0.0, (x, y) -> x + y);

            System.out.println(
                    "Soma dos salarios das pessoa que começam com a letra M: " + String.format("%.2f", somaSalarioM));

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        sc.close();
    }
}
