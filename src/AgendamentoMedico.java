import java.util.Scanner;

public class AgendamentoMedico {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // pacientes ja cadastrados
        String[] cpfsCadastrados = {"11111111111", "22222222222"};

        // horarios da clinica
        String[] especialidades = {"Cardiologia", "Cardiologia", "Cardiologia", "Pediatria", "Dermatologia"};
        String[] horarios = {"08:00", "09:00", "10:00", "14:00", "15:00"};
        boolean[] ocupado = {false, true, false, true, true};

        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Especialidade desejada: ");
        String especialidade = sc.nextLine();

        boolean cadastrado = false;
        for (int i = 0; i < cpfsCadastrados.length; i++) {
            if (cpfsCadastrados[i].equals(cpf)) {
                cadastrado = true;
            }
        }

        if (!cadastrado) {
            System.out.println("Paciente não cadastrado.");
        } else {
            // mostra os horarios livres da especialidade
            int livres = 0;
            for (int i = 0; i < horarios.length; i++) {
                if (especialidades[i].equalsIgnoreCase(especialidade) && !ocupado[i]) {
                    if (livres == 0) {
                        System.out.println("Horarios livres:");
                    }
                    System.out.println("- " + horarios[i]);
                    livres++;
                }
            }

            if (livres == 0) {
                System.out.println("Não há horários disponíveis.");
            } else {
                System.out.print("Escolha um horario: ");
                String escolhido = sc.nextLine();

                int posicao = -1;
                for (int i = 0; i < horarios.length; i++) {
                    if (especialidades[i].equalsIgnoreCase(especialidade) && horarios[i].equals(escolhido)) {
                        posicao = i;
                    }
                }

                if (posicao == -1 || ocupado[posicao]) {
                    System.out.println("Horário indisponível.");
                } else {
                    // registra a consulta
                    ocupado[posicao] = true;
                    System.out.println("Consulta de " + especialidade + " as " + escolhido + " para " + nome);
                    System.out.println("Confirmação enviada.");
                    System.out.println("Consulta agendada com sucesso.");
                }
            }
        }

        System.out.println("Sistema encerrado.");
        sc.close();
    }
}
