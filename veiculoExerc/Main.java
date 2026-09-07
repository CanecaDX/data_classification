import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 3;
        
        OffRoad jipe = new OffRoad(5, 60, 11.0f, 30);
        Truck caminhao = criaTruck(scanner);

        while (opcao != 0) {
            System.out.println("\n=== MENU DE VEÍCULOS ===");
            System.out.println("1. Exibir dados do Caminhão (Truck)");
            System.out.println("2. Exibir dados do Off-Road");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n--- DADOS DO CAMINHÃO ---");
                    System.out.println("Passageiros: " + caminhao.getPassengers());
                    System.out.println("Capacidade de Combustível: " + caminhao.getFuelCap());
                    System.out.println("Milhas por Galão (MPG): " + caminhao.getMpg());
                    System.out.println("Capacidade de Carga: " + caminhao.getCargoCap());
                    break;

                case 2:
                    System.out.println("\n--- DADOS DO OFF-ROAD ---");
                    System.out.println("Passageiros: " + jipe.getPassengers());
                    System.out.println("Capacidade de Combustível: " + jipe.getFuelCap());
                    System.out.println("Milhas por Galão (MPG): " + jipe.getMpg());
                    System.out.println("Distância do Solo: " + jipe.getGroundClearance());
                    break;

                case 0:
                    System.out.println("\nEncerrando o programa...");
                    break;

                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }
    
	public static Truck criaTruck(Scanner input){
			System.out.print("Insira o número de passageiros do veiculo: ");
			int passengers = input.nextInt();
			System.out.print("Insira a capacidade do tanque de combustível: ");
			int fuelCap = input.nextInt();
			System.out.print("Insira as milhas por galao do veículo: ");
			float mpg = input.nextFloat();
			System.out.print("Insira a capacidade de carga do veículo(L): ");
			int cargoCap = input.nextInt();
			return (new Truck(passengers, fuelCap, mpg, cargoCap));
	}
}
