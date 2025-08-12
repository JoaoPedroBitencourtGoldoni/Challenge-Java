package model;

public class Chatbot {
    private int id;
    private String nome = "IMREA Assistente";
    private String versao;


    public Chatbot(int id, String nome, String versao) {
        this.id = id;
        this.nome = nome;
        this.versao = versao;
    }

    public Chatbot(int id, String versao) {
        this.id = id;
        this.versao = versao;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getVersao() {
        return versao;
    }

    public void setVersao(String versao) {
        this.versao = versao;
    }


    public String responderMensagem(String msg) {
        return "Resposta automática para: " + msg;
    }

    public void interagir() {
        System.out.println("Iniciando interação com o chatbot...");
    }
}
