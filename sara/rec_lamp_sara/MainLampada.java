package rec_lamp_sara;

import java.util.Scanner;

public class MainLampada {
    public static void main() {
        Scanner scanner = new Scanner(System.in);

        Bateria bateria = new Bateria(100);
        System.out.println("Bateria criada com carga: " + bateria.getCarga());

        Lampada lampada = new Lampada(bateria);

        Interruptor interruptor = new Interruptor();
        interruptor.adicionarLampada(lampada);

        int op = -1;

        while (op != 0) {
            System.out.println("\n-- MENU --");
            System.out.println("1) Ligar");
            System.out.println("2) Desligar");
            System.out.println("0) Sair");
            System.out.print("Escolha uma opção: ");
            op = Integer.parseInt(scanner.nextLine());

            switch (op) {
                case 1:
                    if (interruptor.isLigado()) {
                        System.out.println("Aviso: O interruptor já está ligado!");
                    } else {
                        interruptor.ligar();
                        System.out.println("Interruptor foi ligado!");
                    }
                    System.out.println("Status da lâmpada: " + (lampada.isAcesa() ? "Acesa" : "Apagada"));
                    System.out.println("Carga atual da bateria: " + bateria.getCarga());
                    break;

                case 2:
                    if (!interruptor.isLigado()) {
                        System.out.println("Aviso: O interruptor já está desligado!");
                    } else {
                        interruptor.desligar();
                        System.out.println("Interruptor foi desligado!");
                    }
                    System.out.println("Status da lâmpada: " + (lampada.isAcesa() ? "Acesa" : "Apagada"));
                    System.out.println("Carga atual da bateria: " + bateria.getCarga());
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida! Escolha uma opção do menu.");
            }
        }

        scanner.close();
    }
}