package model;

public class SistemaNotificacao {

    public void enviarSMS(Paciente paciente, String mensagem) {
        System.out.println("Enviando SMS para " + paciente.getTelefone() + ": " + mensagem);
    }

    public void enviarEmail(Paciente paciente, String mensagem) {
        System.out.println("Enviando Email para " + paciente.getEmail() + ": " + mensagem);
    }

    public void enviarPush(Paciente paciente, String mensagem) {
        System.out.println("Enviando Notificação Push para " + paciente.getNome() + ": " + mensagem);
    }
}
