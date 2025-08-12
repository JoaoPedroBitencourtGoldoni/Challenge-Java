package model;

import java.time.LocalDateTime;

public class Reagendamento {
    private int id;
    private Consulta consultaOriginal;
    private LocalDateTime novaDataHora;

    public Reagendamento() {}

    public Reagendamento(int id, Consulta consultaOriginal, LocalDateTime novaDataHora) {
        this.id = id;
        this.consultaOriginal = consultaOriginal;
        this.novaDataHora = novaDataHora;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Consulta getConsultaOriginal() { return consultaOriginal; }
    public void setConsultaOriginal(Consulta consultaOriginal) { this.consultaOriginal = consultaOriginal; }

    public LocalDateTime getNovaDataHora() { return novaDataHora; }
    public void setNovaDataHora(LocalDateTime novaDataHora) { this.novaDataHora = novaDataHora; }

    public void solicitarReagendamento() {
        System.out.println("Reagendamento solicitado para: " + novaDataHora);
    }
}
