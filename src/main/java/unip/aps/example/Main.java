package unip.aps.example;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static Jogador jogador;
    private static Loja loja;
    private static Instituicao instituicao;
    private static Dias dias;

    public static void main(String[] args) {
        iniciar();
        loop();

        sc.close();
    }

    public static void iniciar() {
        exibirIntro();

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        jogador = new Jogador(nome);
        loja = new Loja();

        int limiteDias = 3;
        int tempoPorDia = 24;
        int metaPontos = 500;

        dias = new Dias(limiteDias, tempoPorDia);
        instituicao = new Instituicao("Prefeitura Verde", metaPontos);

        System.out.println("\nVocê terá " + limiteDias + " dias para juntar pelo menos " + metaPontos + " pontos.");
        System.out.println("Complete tarefas, compre itens e tente salvar a cidade!");

        pausar();
    }

    public static void loop() {
        while (!dias.jogoAcabou()) {
            limparTerminal();

            jogador.exibirStatus();

            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Plantar árvores");
            System.out.println("2 - Limpar lixo");
            System.out.println("3 - Denunciar poluição");
            System.out.println("4 - Loja");
            System.out.println("5 - Ver inventário");
            System.out.println("0 - Encerrar jogo");
            System.out.print("Escolha: ");

            int opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    executarTarefa(new MissaoPlantio());
                    break;

                case 2:
                    executarTarefa(new MissaoLimpeza());
                    break;

                case 3:
                    executarTarefa(new MissaoDenuncia());
                    break;

                case 4:
                    abrirLoja();
                    break;

                case 5:
                    jogador.exibirInventario();
                    pausar();
                    break;

                case 0:
                    System.out.println("Você decidiu encerrar o jogo antes do fim.");
                    dias.consumirTempo(9999);
                    break;

                default:
                    System.out.println("Opção inválida.");
                    pausar();
                    break;
            }
        }

        limparTerminal();
        instituicao.avaliarJogador(jogador);
    }

    private static void executarTarefa(Missao missao) {
        ResultadoMissao resultado = jogador.realizarMissao(missao);

        if (resultado.isConcluida()) {
            dias.consumirTempo(resultado.getTempoGasto());
        }

        pausar();
    }

    private static void abrirLoja() {
        boolean comprando = true;

        while (comprando) {
            limparTerminal();

            jogador.exibirStatus();
            loja.exibirCatalogo();

            System.out.print("Escolha um item para comprar: ");
            int opcao = lerInteiro();

            if (opcao == 0) {
                comprando = false;
            } else {
                loja.comprar(jogador, opcao);
                pausar();
            }
        }
    }

    public static int lerInteiro() {
        while (!sc.hasNextInt()) {
            System.out.println("Entrada inválida. Digite um número.");
            sc.next();
            System.out.print("Escolha: ");
        }

        int valor = sc.nextInt();
        sc.nextLine();

        return valor;
    }

    public static void limparTerminal() {
        try {
            String os = System.getProperty("os.name").toLowerCase();

            if (os.contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    public static void pausar() {
        System.out.println("\nPressione ENTER para continuar...");
        sc.nextLine();
    }

    public static void exibirIntro() {
        System.out.println("""
                   ____  ____  ____ 
                  |  _ \\|  _ \\/ ___|
                  | |_) | |_) | |  _
                  |  _ <|  __/| |_| |
                  |_| \\_\\_|    \\____|
                  
                  ECO WARRIORS
                  Um RPG de texto sobre sustentabilidade
                """);
    }
}