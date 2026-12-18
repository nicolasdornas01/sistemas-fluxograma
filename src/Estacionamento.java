import java.util.Scanner;

public class Estacionamento {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalVagas = 5;
        int vagasOcupadas = 4;

        // entrada
        System.out.print("Placa do veiculo: ");
        String placa = sc.nextLine();
        System.out.print("Tipo do veiculo (carro ou moto): ");
        String tipo = sc.nextLine();

        if (vagasOcupadas >= totalVagas) {
            System.out.println("Estacionamento lotado.");
            System.out.println("Processo encerrado.");
            sc.close();
            return;
        }

        System.out.print("Horario de entrada (HH:mm): ");
        String entrada = sc.nextLine();
        vagasOcupadas++;
        System.out.println("Entrada registrada: " + placa + " (" + tipo + ") as " + entrada);

        // saida
        System.out.print("\nSaida - informe a placa: ");
        String placaSaida = sc.nextLine();

        if (!placaSaida.equalsIgnoreCase(placa)) {
            System.out.println("Veiculo nao encontrado.");
            System.out.println("Processo encerrado.");
            sc.close();
            return;
        }

        System.out.print("Horario de saida (HH:mm): ");
        String saida = sc.nextLine();

        // calcula o tempo em minutos
        String[] e = entrada.split(":");
        String[] s = saida.split(":");
        int minEntrada = Integer.parseInt(e[0]) * 60 + Integer.parseInt(e[1]);
        int minSaida = Integer.parseInt(s[0]) * 60 + Integer.parseInt(s[1]);
        int minutos = minSaida - minEntrada;

        // ate 1 hora = 10 reais, cada hora a mais (ou fracao) = 5 reais
        double valor = 10.0;
        if (minutos > 60) {
            int horasAdicionais = (minutos - 60 + 59) / 60;
            valor += horasAdicionais * 5.0;
        }

        System.out.println("Tempo estacionado: " + (minutos / 60) + "h" + (minutos % 60) + "min");
        System.out.printf("Valor total: R$ %.2f%n", valor);

        System.out.print("Forma de pagamento (dinheiro, pix ou cartao): ");
        String pagamento = sc.nextLine();

        boolean aprovado = true;
        if (pagamento.equalsIgnoreCase("cartao")) {
            System.out.print("Numero do cartao: ");
            String cartao = sc.nextLine();
            // simulacao: cartao precisa ter 16 digitos
            aprovado = cartao.length() == 16;
        }

        if (!aprovado) {
            System.out.println("Pagamento não autorizado.");
        } else {
            vagasOcupadas--;
            System.out.println("Pagamento registrado.");
            System.out.println("Saída liberada.");
        }

        System.out.println("Processo encerrado.");
        sc.close();
    }
}
