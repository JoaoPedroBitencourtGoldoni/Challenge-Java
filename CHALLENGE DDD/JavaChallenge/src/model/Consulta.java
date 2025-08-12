package model;

import java.time.LocalDateTime;

public class Consulta {
    private int id;
    private LocalDateTime dataHora;
    private String especialidade;
    private String local;
    private StatusConsulta status;

    public Consulta() {}

    public Consulta(int id, LocalDateTime dataHora, String especialidade, String local, StatusConsulta status) {
        this.id = id;
        this.dataHora = dataHora;
        this.especialidade = especialidade;
        this.local = local;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public StatusConsulta getStatus() { return status; }
    public void setStatus(StatusConsulta status) { this.status = status; }

    public void agendar() {
        this.status = StatusConsulta.AGENDADA;
    }

    public void cancelar() {
        this.status = StatusConsulta.CANCELADA;
    }

    public void confirmar() {
        this.status = StatusConsulta.CONFIRMADA;
    }

    @Override
    public String toString() {
        return "Consulta: " + especialidade + " em " + local + " às " + dataHora + " [" + status + "]";
    }
}
