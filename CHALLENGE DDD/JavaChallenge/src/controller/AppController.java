package controller;

import model.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class AppController {

    private static final String[] tiposDeficiencia = {
            "Deficiência auditiva",
            "Deficiência visual",
            "Deficiência física",
            "Deficiência intelectual",
            "Deficiência auditiva e visual"
    };

    private static final String[] especialidades = {
            "Fisioterapia",
            "Terapia Ocupacional",
            "Fonoaudiologia",
            "Psicologia e Psiquiatria",
            "Neurologia",
            "Ortopedia",
            "Oftalmologia e Otorrinolaringologia",
            "Endocrinologia e Nutrição"
    };

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Cadastro de Paciente ===");
        System.out.print("Nome completo: ");
        String nome = scanner.nextLine();
        while (!nome.trim().contains(" ")) {
            System.out.println("Erro: você deve digitar nome e sobrenome:");
            System.out.print("Nome completo: ");
            nome = scanner.nextLine();
        }


        System.out.print("CPF (somente números): ");
        String cpf = scanner.nextLine();
        while (!cpf.matches("\\d{11}")) {
            System.out.print("CPF inválido. Digite apenas números:");
            cpf = scanner.nextLine();
        }

        System.out.print("DDD + Telefone (somente números): ");
        String telefone = scanner.nextLine();
        while (!telefone.matches("\\d{11}")) {
            System.out.print("Telefone inválido. Digite 11 números: ");
            telefone = scanner.nextLine();
        }

        System.out.print("Email: ");
        String email = scanner.nextLine();
        while (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            System.out.print("Email inválido. Tente novamente: ");
            email = scanner.nextLine();
        }

        System.out.println("Tipo de deficiência:");
        for (int i = 0; i < tiposDeficiencia.length; i++) {
            System.out.printf("%d - %s\n", i + 1, tiposDeficiencia[i]);
        }
        System.out.print("Escolha (1-5): ");
        int tipoDefIndex = scanner.nextInt();
        scanner.nextLine();
        while (tipoDefIndex < 1 || tipoDefIndex > 5) {
            System.out.print("Opção inválida. Escolha (1-5): ");
            tipoDefIndex = scanner.nextInt();
            scanner.nextLine();
        }

        Paciente paciente = new Paciente(1, nome, cpf, telefone, email, tiposDeficiencia[tipoDefIndex - 1]);

        System.out.println("Especialidade:");
        for (int i = 0; i < especialidades.length; i++) {
            System.out.printf("%d - %s\n", i + 1, especialidades[i]);
        }
        System.out.print("Escolha (1-8): ");
        int especIndex = scanner.nextInt();
        scanner.nextLine();
        while (especIndex < 1 || especIndex > 8) {
            System.out.print("Opção inválida. Escolha (1-8): ");
            especIndex = scanner.nextInt();
            scanner.nextLine();
        }

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate data;
        while (true) {
            System.out.print("Digite a data da consulta (dia, mês e ano) no formato Dia/Mes/Ano: ");
            String dataStr = scanner.nextLine();
            try {
                data = LocalDate.parse(dataStr, dateFormatter);
                if (data.isBefore(LocalDate.now())) {
                    System.out.println("Data inválida. Você não pode escolher uma data anterior a hoje.");
                } else {
                    break;  // Data válida: hoje ou depois
                }
            } catch (Exception e) {
                System.out.println("Data inválida. Por favor, digite no formato Dia/Mes/Ano:");
            }
        }

        LocalTime horaInicio = LocalTime.of(8, 0);
        LocalTime horaFim = LocalTime.of(19, 0);

        List<LocalTime> horarios = new ArrayList<>();
        for (LocalTime hora = horaInicio; !hora.isAfter(horaFim); hora = hora.plusMinutes(30)) {
            horarios.add(hora);
        }

        System.out.println("Escolha o horário da consulta:");
        for (int i = 0; i < horarios.size(); i++) {
            System.out.printf("%d - %s\n", i + 1, horarios.get(i).format(DateTimeFormatter.ofPattern("HH:mm")));
        }

        int escolha = 0;
        while (true) {
            System.out.print("Digite o número do horário desejado: ");
            String entrada = scanner.nextLine();
            try {
                escolha = Integer.parseInt(entrada);
                if (escolha >= 1 && escolha <= horarios.size()) {
                    break;
                } else {
                    System.out.println("Opção inválida. Escolha entre 1 e " + horarios.size());
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite apenas números:");
            }
        }

        LocalTime horaEscolhida = horarios.get(escolha - 1);
        LocalDateTime dataHora = LocalDateTime.of(data, horaEscolhida);

        String dataFormatada = dataHora.toLocalDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String horaFormatada = dataHora.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"));

        Consulta consulta = new Consulta(1, dataHora, especialidades[especIndex - 1], "Online via IMREA", StatusConsulta.AGENDADA);

        System.out.println("\nPaciente cadastrado com sucesso!");
        System.out.println("Nome: " + paciente.getNome());
        System.out.println("Deficiência: " + paciente.getTipoDeficiencia());
        System.out.println("Consulta marcada para o dia " + dataFormatada + ", no horário de " + horaFormatada);
        System.out.println("Especialidade: " + consulta.getEspecialidade());
        System.out.println("Local: " + consulta.getLocal());
    }
}
