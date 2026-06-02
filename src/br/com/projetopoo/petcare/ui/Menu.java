package br.com.projetopoo.petcare.ui;

import br.com.projetopoo.petcare.exception.PersistenciaException;
import br.com.projetopoo.petcare.exception.PetCareException;
import br.com.projetopoo.petcare.model.Agendamento;
import br.com.projetopoo.petcare.model.Cliente;
import br.com.projetopoo.petcare.model.Pet;
import br.com.projetopoo.petcare.service.SistemaPetCare;

import java.util.Scanner;

public class Menu {
    private Scanner scanner;
    private SistemaPetCare sistema;

    public Menu() throws PersistenciaException {
        this.scanner = new Scanner(System.in);
        this.sistema = new SistemaPetCare();
    }

    public void iniciar() {
        int opcao = -1;

        try {
            do {
                exibirMenuPrincipal();
                opcao = lerInteiro("Escolha uma opção: ");

                switch (opcao) {
                    case 1:
                        cadastrarCliente();
                        break;
                    case 2:
                        cadastrarPet();
                        break;
                    case 3:
                        agendarServico();
                        break;
                    case 4:
                        listarClientes();
                        break;
                    case 5:
                        listarPets();
                        break;
                    case 6:
                        listarAgendamentos();
                        break;
                    case 0:
                        System.out.println("Sistema encerrado.");
                        break;
                    default:
                        System.out.println("Erro: opção inválida. Escolha uma opção existente no menu.");
                }
            } while (opcao != 0);
        } catch (RuntimeException erro) {
            System.out.println("Erro inesperado no menu: " + erro.getMessage());
        } finally {
            scanner.close();
            System.out.println("Recursos do sistema liberados.");
        }
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n===== PETCARE - SISTEMA DE PETSHOP =====");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Cadastrar pet");
        System.out.println("3 - Agendar serviço");
        System.out.println("4 - Listar clientes");
        System.out.println("5 - Listar pets");
        System.out.println("6 - Listar agendamentos");
        System.out.println("0 - Sair");
    }

    private void cadastrarCliente() {
        System.out.println("\n--- Cadastrar Cliente ---");
        String nome = lerTexto("Nome: ");
        String telefone = lerTexto("Telefone: ");
        String email = lerTexto("Email: ");

        try {
            Cliente cliente = sistema.cadastrarCliente(nome, telefone, email);
            System.out.println("Cliente cadastrado com sucesso: " + cliente);
        } catch (PetCareException erro) {
            System.out.println("Erro ao cadastrar cliente: " + erro.getMessage());
        }
    }

    private void cadastrarPet() {
        System.out.println("\n--- Cadastrar Pet ---");

        if (sistema.getClientes().isEmpty()) {
            System.out.println("Erro: cadastre um cliente antes de cadastrar um pet.");
            return;
        }

        listarClientes();
        int idCliente = lerInteiro("Informe o ID do dono: ");
        String nome = lerTexto("Nome do pet: ");
        String especie = lerTexto("Espécie: ");
        String raca = lerTexto("Raça: ");
        int idade = lerInteiro("Idade: ");

        try {
            Pet pet = sistema.cadastrarPet(nome, especie, raca, idade, idCliente);
            System.out.println("Pet cadastrado com sucesso: " + pet);
        } catch (PetCareException erro) {
            System.out.println("Erro ao cadastrar pet: " + erro.getMessage());
        }
    }

    private void agendarServico() {
        System.out.println("\n--- Agendar Serviço ---");

        if (sistema.getClientes().isEmpty() || sistema.getPets().isEmpty()) {
            System.out.println("Erro: cadastre pelo menos um cliente e um pet antes de agendar.");
            return;
        }

        listarClientes();
        int idCliente = lerInteiro("Informe o ID do cliente: ");

        listarPets();
        int idPet = lerInteiro("Informe o ID do pet: ");

        String servico = lerTexto("Serviço, ex: banho, tosa ou consulta: ");
        String data = lerTexto("Data, ex: 05/05/2026: ");
        String horario = lerTexto("Horário, ex: 14:30: ");

        try {
            Agendamento agendamento = sistema.agendarServico(idCliente, idPet, servico, data, horario);
            System.out.println("Agendamento realizado com sucesso: " + agendamento);
        } catch (PetCareException erro) {
            System.out.println("Erro ao agendar serviço: " + erro.getMessage());
        }
    }

    private void listarClientes() {
        System.out.println("\n--- Clientes Cadastrados ---");
        if (sistema.getClientes().isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (Cliente cliente : sistema.getClientes()) {
            System.out.println(cliente);
        }
    }

    private void listarPets() {
        System.out.println("\n--- Pets Cadastrados ---");
        if (sistema.getPets().isEmpty()) {
            System.out.println("Nenhum pet cadastrado.");
            return;
        }

        for (Pet pet : sistema.getPets()) {
            System.out.println(pet);
        }
    }

    private void listarAgendamentos() {
        System.out.println("\n--- Agendamentos ---");
        if (sistema.getAgendamentos().isEmpty()) {
            System.out.println("Nenhum agendamento cadastrado.");
            return;
        }

        for (Agendamento agendamento : sistema.getAgendamentos()) {
            System.out.println(agendamento);
        }
    }

    private int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException erro) {
                System.out.println("Erro: digite um número inteiro válido.");
            }
        }
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
}
