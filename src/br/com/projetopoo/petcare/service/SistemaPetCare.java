package br.com.projetopoo.petcare.service;

import br.com.projetopoo.petcare.model.Agendamento;
import br.com.projetopoo.petcare.model.Cliente;
import br.com.projetopoo.petcare.model.Pet;

import java.util.ArrayList;
import java.util.List;

public class SistemaPetCare {
    private List<Cliente> clientes;
    private List<Pet> pets;
    private List<Agendamento> agendamentos;
    private int proximoIdCliente;
    private int proximoIdPet;
    private int proximoIdAgendamento;

    public SistemaPetCare() {
        this.clientes = new ArrayList<>();
        this.pets = new ArrayList<>();
        this.agendamentos = new ArrayList<>();
        this.proximoIdCliente = 1;
        this.proximoIdPet = 1;
        this.proximoIdAgendamento = 1;
    }

    public Cliente cadastrarCliente(String nome, String telefone, String email) {
        Cliente cliente = new Cliente(proximoIdCliente, nome, telefone, email);
        clientes.add(cliente);
        proximoIdCliente++;
        return cliente;
    }

    public Pet cadastrarPet(String nome, String especie, String raca, int idade, int idCliente) {
        Cliente dono = buscarClientePorId(idCliente);
        if (dono == null) {
            return null;
        }

        Pet pet = new Pet(proximoIdPet, nome, especie, raca, idade, dono);
        pets.add(pet);
        dono.adicionarPet(pet);
        proximoIdPet++;
        return pet;
    }

    public Agendamento agendarServico(int idCliente, int idPet, String servico, String data, String horario) {
        Cliente cliente = buscarClientePorId(idCliente);
        Pet pet = buscarPetPorId(idPet);

        if (cliente == null || pet == null || pet.getDono().getId() != cliente.getId()) {
            return null;
        }

        Agendamento agendamento = new Agendamento(proximoIdAgendamento, cliente, pet, servico, data, horario);
        agendamentos.add(agendamento);
        proximoIdAgendamento++;
        return agendamento;
    }

    public Cliente buscarClientePorId(int id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    public Pet buscarPetPorId(int id) {
        for (Pet pet : pets) {
            if (pet.getId() == id) {
                return pet;
            }
        }
        return null;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public List<Agendamento> getAgendamentos() {
        return agendamentos;
    }
}
