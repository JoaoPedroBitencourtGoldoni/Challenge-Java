package model;

import java.time.LocalDateTime;

public class Lembrete {
    private int id;
    private Consulta consulta;
    private String mensagem;
    private LocalDateTime dataEnvio;

    public Lembrete() {}

    public Lembrete(int id, Consulta consulta, String mensagem, LocalDateTime dataEnvio) {
        this.id = id;
        this.consulta = consulta;
        this.mensagem = mensagem;
        this.dataEnvio = dataEnvio;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Consulta getConsulta() { return consulta; }
    public void setConsulta(Consulta consulta) { this.consulta = consulta; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }

    public LocalDateTime getDataEnvio() { return dataEnvio; }
    public void setDataEnvio(LocalDateTime dataEnvio) { this.dataEnvio = dataEnvio; }

    public void enviarLembrete() {
        System.out.println("Lembrete enviado: " + mensagem + " em " + dataEnvio);
    }
}
