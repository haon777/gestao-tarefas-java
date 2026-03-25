import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tarefa {
    private String descricao;
    private boolean concluida;
    private Prioridade prioridade;
    private LocalDate dataEntrega; // Novo atributo de data

    public Tarefa(String descricao, Prioridade prioridade, LocalDate dataEntrega) {
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.dataEntrega = dataEntrega;
        this.concluida = false; 
    }

    public void marcarComoConcluida() {
        this.concluida = true;
    }

    public String getStatus() {
        return concluida ? "[X] Concluída" : "[ ] Pendente ";
    }

    // Método novo: Transforma a data do Java no formato BR
    public String getDataFormatada() {
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataEntrega.format(formatador);
    }

    public String getDescricao() { return descricao; }
    public Prioridade getPrioridade() { return prioridade; }
}