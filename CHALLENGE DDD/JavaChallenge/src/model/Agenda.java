package model;

import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private int id;
    private Paciente paciente;
    private List<Consulta> consultas;

    public Agenda() {
        consultas = new ArrayList<>();
    }

    public Agenda(int id, Paciente paciente) {
        this.id = id;
        this.paciente = paciente;
        this.consultas = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public List<Consulta> getConsultas() { return consultas; }
    public void setConsultas(List<Consulta> consultas) { this.consultas = consultas; }

    public void adicionarConsulta(Consulta consulta) {
        consultas.add(consulta);
    }

    public void removerConsulta(Consulta consulta) {
        consultas.remove(consulta);
    }

    public void listarConsultas() {
        for (Consulta c : consultas) {
            System.out.println(c);
        }
    }
}
