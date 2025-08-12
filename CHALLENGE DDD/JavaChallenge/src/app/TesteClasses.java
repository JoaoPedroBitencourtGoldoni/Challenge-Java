package app;
import model.*;
import java.time.LocalDateTime;

public class TesteClasses {
    public static void main(String[] args) {
        // Criando paciente
        Paciente paciente = new Paciente(1, "Maria Silva", "12345678901", "11999999999", "maria@email.com", "Visual");
        System.out.println("Paciente criado: " + paciente.getNome());

        // Criando usuário
        Usuario usuario = new Usuario(1, "admin", "senha123", "Administrador");
        System.out.println("Usuário criado: " + usuario.getLogin());
        System.out.println("Autenticação: " + usuario.autenticar("admin", "senha123"));

        // Criando chatbot
        Chatbot chatbot = new Chatbot(1, "IMREA Assistente", "v1.0");
        chatbot.interagir();
        System.out.println(chatbot.responderMensagem("Olá, preciso de ajuda"));

        // Criando consulta
        Consulta consulta = new Consulta(1, LocalDateTime.of(2025, 6, 1, 14, 30), "Fisioterapia", "Online via IMREA", StatusConsulta.AGENDADA);
        System.out.println(consulta);

        // Mudando status da consulta
        consulta.confirmar();
        System.out.println("Status após confirmação: " + consulta.getStatus());

        // Criando lembrete
        Lembrete lembrete = new Lembrete(1, consulta, "Sua consulta está marcada para amanhã às 14h30.", LocalDateTime.now());
        lembrete.enviarLembrete();

        // Criando mensagem
        Mensagem mensagem = new Mensagem(1, "Estou com dúvida sobre o horário.", LocalDateTime.now(), paciente.getNome());
        mensagem.registrarMensagem();

        // Criando feedback
        Feedback feedback = new Feedback(1, paciente, consulta, 5, "Atendimento excelente!");
        feedback.registrarFeedback();

        // Criando reagendamento
        Reagendamento reagendamento = new Reagendamento(1, consulta, LocalDateTime.of(2025, 6, 3, 10, 0));
        reagendamento.solicitarReagendamento();

        // Criando registro de log
        RegistroLog log = new RegistroLog(1, usuario, "Paciente agendou consulta", LocalDateTime.now());
        log.registrarAcao();

        // Sistema de notificações
        SistemaNotificacao sistemaNotificacao = new SistemaNotificacao();
        sistemaNotificacao.enviarSMS(paciente, "Lembrete: consulta amanhã às 14h30");
        sistemaNotificacao.enviarEmail(paciente, "Confirmação da consulta agendada");
        sistemaNotificacao.enviarPush(paciente, "Nova mensagem do IMREA Assistente");

        // Acessibilidade
        Acessibilidade acessibilidade = new Acessibilidade(true, true, false);

        System.out.println("Teste concluído.");
    }
}
