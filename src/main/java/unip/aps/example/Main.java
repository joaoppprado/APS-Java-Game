package unip.aps.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        Jogador jogador = new Jogador(sc.nextLine());

        Aliado aliado = new Aliado("ONG Verde");
        Vilao vilao = new Vilao("Poluidor X");
        Instituicao instituicao = new Instituicao("Prefeitura", 100);

        boolean rodando = true;

        while (rodando) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Plantar árvores");
            System.out.println("2 - Limpar lixo");
            System.out.println("3 - Denunciar poluição");
            System.out.println("4 - Falar com aliado");
            System.out.println("5 - Encontrar vilão");
            System.out.println("6 - Avaliação");
            System.out.println("0 - Sair");

            int op = sc.nextInt();

            switch (op) {
                case 1:
                    jogador.realizarMissao(new MissaoPlantio(5));
                    break;
                case 2:
                    jogador.realizarMissao(new MissaoLimpeza(10));
                    break;
                case 3:
                    jogador.realizarMissao(new MissaoDenuncia());
                    break;
                case 4:
                    aliado.interagir();
                    aliado.concederRecompensa(jogador);
                    break;
                case 5:
                    vilao.interagir();
                    vilao.sabotar();
                    break;
                case 6:
                    instituicao.avaliarJogador(jogador);
                    break;
                case 0:
                    rodando = false;
                    break;
            }
        }

        sc.close();
    }
}