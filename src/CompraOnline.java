import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class CompraOnline {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // carrinho
        double total = 0;
        String continuar = "S";
        while (continuar.equalsIgnoreCase("S")) {
            System.out.print("Nome do produto: ");
            String produto = sc.nextLine();
            System.out.print("Preco: ");
            double preco = sc.nextDouble();
            System.out.print("Quantidade: ");
            int qtd = sc.nextInt();
            sc.nextLine();

            total += preco * qtd;
            System.out.println(produto + " adicionado ao carrinho.");

            System.out.print("Adicionar outro produto? (S/N): ");
            continuar = sc.nextLine();
        }

        System.out.printf("Total dos produtos: R$ %.2f%n", total);

        // dados do cliente
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        System.out.print("Endereco: ");
        String endereco = sc.nextLine();
        System.out.print("Forma de pagamento: ");
        String pagamento = sc.nextLine();
        System.out.print("Numero do cartao: ");
        String cartao = sc.nextLine();

        // frete
        double frete = total > 500 ? 0 : 25.0;
        if (frete == 0) {
            System.out.println("Frete grátis!");
        } else {
            System.out.println("Taxa de frete: R$ 25.00");
        }
        total += frete;
        System.out.printf("Total a pagar: R$ %.2f%n", total);

        // verificacao do cartao (simulada: cartao precisa ter 16 digitos)
        boolean aprovado = cartao.length() == 16;

        if (!aprovado) {
            System.out.println("Pagamento não autorizado.");
        } else {
            int numeroPedido = new Random().nextInt(90000) + 10000;
            System.out.println("Pedido Nº " + numeroPedido + " registrado.");
            System.out.println("Cliente: " + nome + " - CPF: " + cpf);
            System.out.println("Entrega em: " + endereco);
            System.out.println("Pagamento: " + pagamento);
            System.out.println("Confirmação enviada.");
            System.out.println("Compra realizada com sucesso.");
        }

        System.out.println("Pedido encerrado.");
        sc.close();
    }
}
