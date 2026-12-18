import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class ReservaHotel {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // quartos da rede
        String[] cidades = {"Belo Horizonte", "Belo Horizonte", "Belo Horizonte", "Salvador", "Salvador"};
        int[] numeros = {101, 102, 201, 10, 20};
        int[] capacidade = {2, 4, 2, 2, 3};
        double[] diaria = {180.0, 280.0, 220.0, 250.0, 320.0};
        boolean[] disponivel = {true, true, false, false, false};

        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.print("Check-in (dd/mm/aaaa): ");
        LocalDate checkIn = LocalDate.parse(sc.nextLine(), fmt);
        System.out.print("Check-out (dd/mm/aaaa): ");
        LocalDate checkOut = LocalDate.parse(sc.nextLine(), fmt);
        System.out.print("Quantidade de hospedes: ");
        int hospedes = sc.nextInt();
        sc.nextLine();

        // pesquisa quartos
        int encontrados = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (cidades[i].equalsIgnoreCase(cidade) && disponivel[i] && capacidade[i] >= hospedes) {
                if (encontrados == 0) {
                    System.out.println("Quartos disponiveis:");
                }
                System.out.printf("Quarto %d - ate %d pessoas - R$ %.2f a diaria%n", numeros[i], capacidade[i], diaria[i]);
                encontrados++;
            }
        }

        if (encontrados == 0) {
            System.out.println("Nenhum quarto disponível.");
            System.out.println("Processo encerrado.");
            sc.close();
            return;
        }

        System.out.print("Numero do quarto escolhido: ");
        int escolhido = sc.nextInt();
        sc.nextLine();

        int quarto = -1;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == escolhido && cidades[i].equalsIgnoreCase(cidade)
                    && disponivel[i] && capacidade[i] >= hospedes) {
                quarto = i;
            }
        }

        if (quarto == -1) {
            System.out.println("Quarto invalido.");
            System.out.println("Processo encerrado.");
            sc.close();
            return;
        }

        long diarias = ChronoUnit.DAYS.between(checkIn, checkOut);
        double total = diarias * diaria[quarto];
        System.out.println("Diarias: " + diarias);
        if (diarias > 5) {
            total = total * 0.90;
            System.out.println("Desconto de 10% aplicado.");
        }
        System.out.printf("Valor total: R$ %.2f%n", total);

        System.out.print("Forma de pagamento (PIX ou Cartao): ");
        String pagamento = sc.nextLine();

        boolean aprovado;
        if (pagamento.equalsIgnoreCase("PIX")) {
            aprovado = true;
        } else if (pagamento.equalsIgnoreCase("Cartao")) {
            System.out.print("Numero do cartao: ");
            aprovado = sc.nextLine().length() == 16; // simulacao
        } else {
            aprovado = false;
        }

        if (!aprovado) {
            System.out.println("Pagamento recusado.");
        } else {
            disponivel[quarto] = false;
            int codigo = new Random().nextInt(90000) + 10000;
            System.out.println("Reserva Nº " + codigo + " - Quarto " + numeros[quarto]);
            System.out.println("Hospedagem registrada.");
            System.out.println("Confirmacao enviada por e-mail.");
            System.out.println("Reserva confirmada.");
        }

        System.out.println("Processo encerrado.");
        sc.close();
    }
}
