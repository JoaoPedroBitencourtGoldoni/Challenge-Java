package model;

public class Paciente {
    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String tipoDeficiencia;

    public Paciente() {}

    public Paciente(int id, String nome, String cpf, String telefone, String email, String tipoDeficiencia) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.tipoDeficiencia = tipoDeficiencia;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTipoDeficiencia() { return tipoDeficiencia; }
    public void setTipoDeficiencia(String tipoDeficiencia) { this.tipoDeficiencia = tipoDeficiencia; }

    public boolean validarDados() {
        return cpf != null && !cpf.isEmpty() && email != null && !email.isEmpty();
    }
}

