package Controller;

import Model.RepositorioDeViagens;
import Model.Viagem;
import View.TelaDeViagens;


import java.util.Scanner;

public class GerenciadorDeViagens {
    private RepositorioDeViagens repositorio;
    private TelaDeViagens tela = new TelaDeViagens();
    private Scanner scanner = new Scanner(System.in);
    private int id = 1;

    public GerenciadorDeViagens(RepositorioDeViagens repositorio) {
        this.repositorio = repositorio;
    }

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n=== Menu de Viagens ===");
            System.out.println("1 - Cadastrar Viagem");
            System.out.println("2 - Listar Viagens");
            System.out.println("3 - Atualizar Viagem");
            System.out.println("4 - Remover Viagem");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrarViagem();
                case 2 -> tela.mostrarViagens(repositorio.listar());
                case 3 -> atualizarViagem();
                case 4 -> removerViagem();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void cadastrarViagem() {
        System.out.print("Destino: ");
        String destino = scanner.nextLine();
        System.out.print("Data: ");
        String data = scanner.nextLine();
        System.out.print("Preço: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();

        Viagem novaViagem = new Viagem(id++, destino, data, preco);
        repositorio.adicionar(novaViagem);
        System.out.println("Viagem cadastrada com sucesso!");
    }

    private void atualizarViagem() {
        System.out.print("ID da viagem para atualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (repositorio.buscarPorId(id) == null) {
            System.out.println("Viagem não encontrada.");
            return;
        }

        System.out.print("Novo destino: ");
        String novoDestino = scanner.nextLine();
        System.out.print("Nova data: ");
        String novaData = scanner.nextLine();
        System.out.print("Novo preço: ");
        double novoPreco = scanner.nextDouble();
        scanner.nextLine();

        Viagem viagemAtualizada = new Viagem(id, novoDestino, novaData, novoPreco);
        repositorio.atualizar(viagemAtualizada);
        System.out.println("Viagem atualizada com sucesso!");
    }

    private void removerViagem() {
        System.out.print("ID da viagem para remover: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        repositorio.remover(id);
        System.out.println("Viagem removida com sucesso!");
    }
}
