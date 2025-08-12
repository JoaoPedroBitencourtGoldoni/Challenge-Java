package model;

import java.time.LocalDateTime;

public class RegistroLog {
    private int id;
    private Usuario usuario;
    private String acao;
    private LocalDateTime dataHora;

    public RegistroLog() {}

    public RegistroLog(int id, Usuario usuario, String acao, LocalDateTime dataHora) {
        this.id = id;
        this.usuario = usuario;
        this.acao = acao;
        this.dataHora = dataHora;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public String getAcao() { return acao; }
    public void setAcao(String acao) { this.acao = acao; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public void registrarAcao() {
        System.out.println("Log: " + acao + " em " + dataHora + " por " + usuario.getLogin());
    }
}
