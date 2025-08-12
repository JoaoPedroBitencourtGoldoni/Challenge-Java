package model;

import java.time.LocalDateTime;

public class Mensagem {
    private int id;
    private String texto;
    private LocalDateTime dataHora;
    private String remetente;

    public Mensagem() {}

    public Mensagem(int id, String texto, LocalDateTime dataHora, String remetente) {
        this.id = id;
        this.texto = texto;
        this.dataHora = dataHora;
        this.remetente = remetente;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getRemetente() { return remetente; }
    public void setRemetente(String remetente) { this.remetente = remetente; }

    public void registrarMensagem() {
        System.out.println("Mensagem registrada de " + remetente + ": " + texto);
    }
}
