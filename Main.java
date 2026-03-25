import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitorText = new Scanner(System.in);
        Scanner leitorNum = new Scanner(System.in);
        ArrayList<Tarefa> listaDeTarefas = new ArrayList<>();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n--- SISTEMA DE TAREFAS DO NOAH ---");
            System.out.println("1 - Adicionar Nova Tarefa");
            System.out.println("2 - Listar Tarefas");
            System.out.println("3 - Concluir Tarefa");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            opcao = leitorNum.nextInt();

            if (opcao == 1) {
                System.out.print("Descrição da Tarefa: ");
                String desc = leitorText.nextLine();
                
                System.out.print("Prioridade (1 - ALTA | 2 - MEDIA | 3 - BAIXA): ");
                int prio = leitorNum.nextInt();
                
                Prioridade p = Prioridade.BAIXA;
                if (prio == 1) p = Prioridade.ALTA;
                else if (prio == 2) p = Prioridade.MEDIA;

                System.out.print("Data de Entrega (DD/MM/AAAA): ");
                String dataStr = leitorText.nextLine();
                
                try {
                    // Tenta converter o texto que você digitou em uma Data real do Java
                    LocalDate data = LocalDate.parse(dataStr, formatador);
                    listaDeTarefas.add(new Tarefa(desc, p, data));
                    System.out.println(">>> Tarefa adicionada com sucesso para " + data.format(formatador) + "!");
                } catch (DateTimeParseException e) {
                    // Se digitar errado (ex: 32/13/2026), o programa não "crasha", só avisa o erro.
                    System.out.println(">>> Erro: Formato de data inválido. Tarefa não cadastrada.");
                }

            } else if (opcao == 2) {
                System.out.println("\n--- SUAS TAREFAS ---");
                if (listaDeTarefas.isEmpty()) {
                    System.out.println("Nenhuma tarefa cadastrada. Dia de folga!");
                } else {
                    for (int i = 0; i < listaDeTarefas.size(); i++) {
                        Tarefa t = listaDeTarefas.get(i);
                        System.out.printf("%d - %s | Prio: %s | Prazo: %s | %s\n", 
                            i, t.getStatus(), t.getPrioridade(), t.getDataFormatada(), t.getDescricao());
                    }
                }

            } else if (opcao == 3) {
                if (listaDeTarefas.isEmpty()) {
                    System.out.println("Nenhuma tarefa para concluir.");
                } else {
                    for (int i = 0; i < listaDeTarefas.size(); i++) {
                        System.out.println(i + " - " + listaDeTarefas.get(i).getDescricao());
                    }
                    System.out.print("Digite o ID da tarefa que você terminou: ");
                    int id = leitorNum.nextInt();
                    
                    if (id >= 0 && id < listaDeTarefas.size()) {
                        listaDeTarefas.get(id).marcarComoConcluida();
                        System.out.println(">>> Parabéns! Tarefa marcada como concluída.");
                    } else {
                        System.out.println(">>> Erro: ID inválido.");
                    }
                }
            }
        }
        System.out.println("Encerrando gerenciador de tarefas. Bom trabalho!");
    }
}