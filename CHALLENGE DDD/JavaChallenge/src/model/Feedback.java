package model;

public class Feedback {
    private int id;
    private Paciente paciente;
    private Consulta consulta;
    private int avaliacao;
    private String comentario;

    public Feedback() {}

    public Feedback(int id, Paciente paciente, Consulta consulta, int avaliacao, String comentario) {
        this.id = id;
        this.paciente = paciente;
        this.consulta = consulta;
        this.avaliacao = avaliacao;
        this.comentario = comentario;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public Consulta getConsulta() { return consulta; }
    public void setConsulta(Consulta consulta) { this.consulta = consulta; }

    public int getAvaliacao() { return avaliacao; }
    public void setAvaliacao(int avaliacao) { this.avaliacao = avaliacao; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public void registrarFeedback() {
        System.out.println("Feedback registrado: " + avaliacao + " estrelas - " + comentario);
    }
}
