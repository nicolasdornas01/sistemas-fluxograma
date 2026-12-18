import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Delivery {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // cliente cadastrado
        String emailCadastrado = "cliente@email.com";
        String senhaCadastrada = "1234";

        // cardapio
        String[] produtos = {"X-Burguer", "X-Bacon", "Pizza Media", "Refrigerante", "Batata Frita"};
        double[] precos = {18.0, 22.0, 45.0, 7.0, 12.0};

        System.out.print("E-mail: ");
        String email = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();

        if (!email.equals(emailCadastrado) || !senha.equals(senhaCadastrada)) {
            System.out.println("Usuário ou senha inválidos.");
            System.out.println("Processo encerrado.");
            sc.close();
            return;
        }

        System.out.println("\nCARDAPIO");
        for (int i = 0; i < produtos.length; i++) {
            System.out.printf("%d - %s: R$ %.2f%n", i + 1, produtos[i], precos[i]);
        }

        double total = 0;
        int opcao = -1;
        while (opcao != 0) {
            System.out.print("Numero do produto (0 para finalizar): ");
            opcao = sc.nextInt();
            if (opcao >= 1 && opcao <= produtos.length) {
                total += precos[opcao - 1];
                System.out.println(produtos[opcao - 1] + " adicionado.");
            } else if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        }
        sc.nextLine();

        System.out.printf("Subtotal: R$ %.2f%n", total);
        if (total < 50) {
            total += 8.0;
            System.out.println("Taxa de entrega: R$ 8.00");
        } else {
            System.out.println("Frete grátis!");
        }
        System.out.printf("Total: R$ %.2f%n", total);

        System.out.print("Forma de pagamento (PIX, Cartao ou Dinheiro): ");
        String pagamento = sc.nextLine();

        boolean aprovado;
        if (pagamento.equalsIgnoreCase("PIX") || pagamento.equalsIgnoreCase("Dinheiro")) {
            aprovado = true;
        } else if (pagamento.equalsIgnoreCase("Cartao")) {
            System.out.print("Numero do cartao: ");
            String cartao = sc.nextLine();
            aprovado = cartao.length() == 16; // simulacao
        } else {
            aprovado = false;
        }

        if (!aprovado) {
            System.out.println("Pagamento não autorizado.");
        } else {
            int numeroPedido = new Random().nextInt(9000) + 1000;
            String status = "Enviado para a cozinha";
            System.out.println("Pedido Nº " + numeroPedido + " registrado.");
            System.out.println("Status: " + status);
            System.out.println("Pedido realizado com sucesso.");
        }

        System.out.println("Processo encerrado.");
        sc.close();
    }
}
