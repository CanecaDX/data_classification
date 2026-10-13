package rec_reservaSala_sara;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainReserva {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        List<Reserva> listaReservas = new ArrayList<>();
        int op = -1;

        while (op != 0) {
            System.out.println("\n-- MENU --");
            System.out.println("1) Nova reserva");
            System.out.println("2) Confirmar reserva");
            System.out.println("3) Cancelar reserva");
            System.out.println("4) Consultar reserva");
            System.out.println("0) Sair");
            System.out.print("Informe uma opção: ");
            op = Integer.parseInt(scanner.nextLine());

            switch (op) {
                case 1:
                    System.out.print("Nome do professor: ");
                    String nome = scanner.nextLine();
                    System.out.print("SIAPE: ");
                    String siape = scanner.nextLine();
                    Professor professor = new Professor(nome, siape);

                    System.out.print("Número da sala: ");
                    String numSala = scanner.nextLine();
                    System.out.print("Capacidade: ");
                    int cap = Integer.parseInt(scanner.nextLine());
                    System.out.println("Tipo (1-Laboratório, 2-Sala de Aula, 3-Auditório, 4-Sala de Reunião): ");
                    int tipoOp = Integer.parseInt(scanner.nextLine());

                    TipoSala tipo = TipoSala.sala_aula;
                    if (tipoOp == 1) tipo = TipoSala.laboratorio;
                    else if (tipoOp == 3) tipo = TipoSala.auditorio;
                    else if (tipoOp == 4) tipo = TipoSala.sala_reuniao;

                    Sala sala = new Sala(numSala, tipo, cap);

                    System.out.print("Data (dd/mm/aaaa): ");
                    String data = scanner.nextLine();
                    System.out.print("Horário (ex: 08:00 - 10:00): ");
                    String horario = scanner.nextLine();

                    Reserva novaReserva = new Reserva(data, horario, sala, professor);
                    listaReservas.add(novaReserva);
                    System.out.println("Reserva solicitada com sucesso! ID gerado: " + novaReserva.getId());
                    break;

                case 2:
                    alterarStatusReserva(listaReservas, scanner, true);
                    break;

                case 3:
                    alterarStatusReserva(listaReservas, scanner, false);
                    break;

                case 4:
                    consultarReservas(listaReservas, scanner);
                    break;

                case 0:
                    System.out.println("Fechando...");
                    break;

                default:
                    System.out.println("Opção inválida! Informe uma das opções do menu.");
            }
        }
        scanner.close();
    }

    //buscar as reservas -- ta buscando por numero de sala, professor ou listando todas
    //Adicionei o atributo id nas reservas pra ficar mais intuitivo de usar os metodos das reservas na main
    private static List<Reserva> buscarReservas(List<Reserva> lista, Scanner scanner) {
        List<Reserva> encontradas = new ArrayList<>();
        if (lista.isEmpty()) {
            return encontradas;
        }

        System.out.println("\nComo deseja buscar?");
        System.out.println("1) Por número da Sala");
        System.out.println("2) Por nome do Professor");
        System.out.println("3) Listar todas");
        System.out.print("Opção: ");
        int opBusca = Integer.parseInt(scanner.nextLine());

        if (opBusca == 1) {
            System.out.print("Informe o número da sala: ");
            String salaBusca = scanner.nextLine();
            for (Reserva r : lista) {
                if (r.getSala().getNumero().equalsIgnoreCase(salaBusca)) {
                    encontradas.add(r);
                }
            }
        } else if (opBusca == 2) {
            System.out.print("Informe o nome do professor: ");
            String profBusca = scanner.nextLine();
            for (Reserva r : lista) {
                if (r.getProfessor().getNome().equalsIgnoreCase(profBusca)) {
                    encontradas.add(r);
                }
            }
        } else if (opBusca == 3) {
            encontradas.addAll(lista);
        }

        return encontradas;
    }

    //alterar o status da reserva 
    private static void alterarStatusReserva(List<Reserva> lista, Scanner scanner, boolean ehConfirmacao) {
        List<Reserva> filtradas = buscarReservas(lista, scanner);

        if (filtradas.isEmpty()) {
            System.out.println("Nenhuma reserva encontrada.");
            return;
        }

        System.out.println("\n-- RESERVAS ENCONTRADAS --");
        for (Reserva r : filtradas) {
            System.out.println(r);
        }

        String acao = ehConfirmacao ? "confirmar" : "cancelar";
        System.out.print("\nInforme o ID da reserva que deseja " + acao + ": ");
        int idBusca = Integer.parseInt(scanner.nextLine());

        Reserva selecionada = null;
        for (Reserva r : filtradas) {
            if (r.getId() == idBusca) {
                selecionada = r;
                break;
            }
        }

        if (selecionada != null) {
            if (ehConfirmacao) {
                selecionada.confirmar();
                System.out.println("Reserva ID " + idBusca + " confirmada com sucesso!");
            } else {
                selecionada.cancelar();
                System.out.println("Reserva ID " + idBusca + " cancelada com sucesso!");
            }
        } else {
            System.out.println("ID inválido ou não pertence às reservas encontradas.");
        }
    }

    //consulta as reservas com base no filtro - professor ou sala ou todas
    private static void consultarReservas(List<Reserva> lista, Scanner scanner) {
        List<Reserva> filtradas = buscarReservas(lista, scanner);

        if (filtradas.isEmpty()) {
            System.out.println("Nenhuma reserva encontrada.");
        } else {
            System.out.println("\n-- RESULTADO DA CONSULTA --");
            for (Reserva r : filtradas) {
                System.out.println(r);
            }
        }
    }
}