package Classes.view;

import Classes.model.*;
import Classes.service.ServicoCampeonato;

import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final ServicoCampeonato service = ServicoCampeonato.getInstancia();

    public static void main(String[] args) {

        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {

                    case 1:
                        cadastrarEquipe();
                        break;

                    case 2:
                        cadastrarParticipante();
                        break;

                    case 3:
                        vincularAtleta();
                        break;

                    case 4:
                        criarPartida();
                        break;

                    case 5:
                        encerrarPartida();
                        break;

                    case 6:
                        exibirClassificacao();
                        break;

                    case 7:
                        listarPartidas();
                        break;

                    case 8:
                        listarParticipantes();
                        break;

                    case 9:
                        listarEquipes();
                        break;

                    case 10:
                        exibirResumoCampeonato();
                        break;

                    case 0:
                        System.out.println("\nEncerrando sistema...");
                        break;

                    default:
                        System.out.println("\nOpção inválida!");
                }

            } catch (IllegalArgumentException | IllegalStateException e) {

                System.out.println("\nErro: " + e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }

    // MENU PRINCIPAL
    private static void exibirMenu() {

        System.out.println("\n========================================");
        System.out.println("       SISTEMA DE GESTÃO DE TORNEIOS");
        System.out.println("========================================");
        System.out.println("1  - Cadastrar equipe");
        System.out.println("2  - Cadastrar participante");
        System.out.println("3  - Vincular atleta à equipe");
        System.out.println("4  - Criar partida");
        System.out.println("5  - Encerrar partida");
        System.out.println("6  - Consultar classificação");
        System.out.println("7  - Listar partidas");
        System.out.println("8  - Listar participantes");
        System.out.println("9  - Listar equipes");
        System.out.println("10 - Resumo do campeonato");
        System.out.println("0  - Sair");
        System.out.println("========================================");
    }

    // CADASTRAR EQUIPE
    private static void cadastrarEquipe() {

        System.out.println("\n--- CADASTRAR EQUIPE ---");

        System.out.print("Nome da equipe: ");
        String nome = sc.nextLine();

        Equipe equipe = service.cadastrarEquipe(nome);

        System.out.println("\nEquipe cadastrada com sucesso!");
        System.out.println("Nome: " + equipe.getNome());
    }

    // CADASTRAR PARTICIPANTE
    private static void cadastrarParticipante() {

        System.out.println("\n--- CADASTRAR PARTICIPANTE ---");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.println("\nTipo de participante:");
        System.out.println("1 - Atleta");
        System.out.println("2 - Capitão");

        int tipo = lerInteiro("Escolha: ");

        if (tipo != 1 && tipo != 2) {
            throw new IllegalArgumentException(
                    "Tipo de participante inválido.");
        }

        int camisa = lerInteiro("Número da camisa: ");

        System.out.print("Posição: ");
        String posicao = sc.nextLine();

        String codigoCapitao = "";

        if (tipo == 2) {
            System.out.print("Código de autorização: ");
            codigoCapitao = sc.nextLine();
        }

        Atleta atleta = service.criarParticipante(
                tipo == 2 ? "CAPITAO" : "ATLETA",
                nome,
                cpf,
                camisa,
                posicao,
                codigoCapitao);

        System.out.println("\nParticipante cadastrado!");
        System.out.println(atleta.exibirDados());
    }

    // VINCULAR ATLETA À EQUIPE
    private static void vincularAtleta() {

        System.out.println("\n--- VINCULAR ATLETA ---");

        System.out.print("CPF do atleta: ");
        String cpf = sc.nextLine();

        System.out.print("Nome da equipe: ");
        String nomeEquipe = sc.nextLine();

        service.vincularAtleta(cpf, nomeEquipe);

        System.out.println("\nAtleta vinculado com sucesso!");
    }

    // CRIAR PARTIDA
    private static void criarPartida() {

        System.out.println("\n--- CRIAR PARTIDA ---");

        int id = lerInteiro("ID da partida: ");

        System.out.print("Equipe da casa: ");
        String casa = sc.nextLine();

        System.out.print("Equipe visitante: ");
        String visitante = sc.nextLine();

        Partida partida = service.criarPartida(
                id,
                casa,
                visitante);

        System.out.println("\nPartida criada com sucesso!");
        System.out.println(partida.exibirResumo());
    }

    // ENCERRAR PARTIDA
    private static void encerrarPartida() {

        System.out.println("\n--- ENCERRAR PARTIDA ---");

        int id = lerInteiro("ID da partida: ");

        int setsCasa = lerInteiro(
                "Sets da equipe da casa: ");

        int setsVisitante = lerInteiro(
                "Sets da equipe visitante: ");

        System.out.print("Observação: ");
        String observacao = sc.nextLine();

        service.encerrarPartida(
                id,
                setsCasa,
                setsVisitante,
                observacao);

        System.out.println("\nPartida encerrada com sucesso!");
    }

    // CONSULTAR CLASSIFICAÇÃO
    private static void exibirClassificacao() {

        System.out.println("\n========== CLASSIFICAÇÃO ==========");

        int posicao = 1;

        for (Equipe equipe : service.getTabelaOrdenada()) {

            System.out.println(
                    posicao + "º - " +
                            equipe.obterResumoClassificacao());

            posicao++;
        }

        if (posicao == 1) {
            System.out.println("Nenhuma equipe cadastrada.");
        }

        System.out.println("===================================");
    }

    // LISTAR PARTIDAS
    private static void listarPartidas() {

        System.out.println("\n========== PARTIDAS ==========");

        for (Partida partida : service.getCampeonato().getPartidas()) {

            System.out.println(partida.exibirResumo());
            System.out.println("--------------------------------");
        }

        if (service.getCampeonato().getPartidas().isEmpty()) {
            System.out.println("Nenhuma partida cadastrada.");
        }
    }

    // LISTAR PARTICIPANTES
    private static void listarParticipantes() {

        System.out.println("\n======= PARTICIPANTES =======");

        for (Participante participante : service.getParticipantes()) {

            System.out.println(participante.exibirDados());
            System.out.println("-----------------------------");
        }

        if (service.getParticipantes().isEmpty()) {
            System.out.println("Nenhum participante cadastrado.");
        }
    }

    // LISTAR EQUIPES
    private static void listarEquipes() {

        System.out.println("\n========== EQUIPES ==========");

        for (Equipe equipe : service.getEquipes()) {

            System.out.println("\nEquipe: " + equipe.getNome());

            if (equipe.getElenco().isEmpty()) {
                System.out.println("Nenhum atleta vinculado.");
            }

            for (Atleta atleta : equipe.getElenco()) {
                System.out.println(atleta.exibirDados());
            }

            System.out.println("-----------------------------");
        }

        if (service.getEquipes().isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada.");
        }
    }

    // RESUMO DO CAMPEONATO
    private static void exibirResumoCampeonato() {

        System.out.println("\n======= RESUMO DO CAMPEONATO =======");

        System.out.println(
                service.getCampeonato().exibirResumo());

        System.out.println(
                "Participantes cadastrados: " +
                        service.getParticipantes().size());

        System.out.println("====================================");
    }

    // MÉTODO AUXILIAR PARA LEITURA DE INTEIROS
    private static int lerInteiro(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            try {
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println(
                        "Valor inválido! Digite um número inteiro.");
            }
        }
    }
}
