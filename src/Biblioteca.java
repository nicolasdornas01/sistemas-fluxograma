import java.util.Scanner;

public class Biblioteca {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // dados ja cadastrados no sistema
        int[] matriculas = {1001, 1002, 1003};
        boolean[] temMulta = {false, true, false};
        int[] livrosEmprestados = {1, 0, 3};

        int[] codigosLivros = {10, 20, 30};
        String[] titulos = {"Java Basico", "Logica de Programacao", "Banco de Dados"};
        int[] estoque = {2, 0, 1};

        System.out.print("Informe sua matricula: ");
        int matricula = sc.nextInt();

        // procura a matricula
        int aluno = -1;
        for (int i = 0; i < matriculas.length; i++) {
            if (matriculas[i] == matricula) {
                aluno = i;
            }
        }

        if (aluno == -1) {
            System.out.println("Aluno não encontrado.");
        } else if (temMulta[aluno]) {
            System.out.println("Empréstimo bloqueado por multa.");
        } else if (livrosEmprestados[aluno] >= 3) {
            System.out.println("Limite de empréstimos atingido.");
        } else {
            System.out.print("Informe o codigo do livro: ");
            int codigo = sc.nextInt();

            int livro = -1;
            for (int i = 0; i < codigosLivros.length; i++) {
                if (codigosLivros[i] == codigo) {
                    livro = i;
                }
            }

            if (livro == -1 || estoque[livro] == 0) {
                System.out.println("Livro indisponível.");
            } else {
                // registra o emprestimo e atualiza o estoque
                livrosEmprestados[aluno]++;
                estoque[livro]--;
                System.out.println("Livro: " + titulos[livro]);
                System.out.println("Empréstimo realizado com sucesso.");
            }
        }

        System.out.println("Sistema encerrado.");
        sc.close();
    }
}
