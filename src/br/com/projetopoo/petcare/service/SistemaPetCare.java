package br.com.projetopoo.petcare.service;

import br.com.projetopoo.petcare.dao.AgendamentoDAO;
import br.com.projetopoo.petcare.dao.ClienteDAO;
import br.com.projetopoo.petcare.dao.PetDAO;
import br.com.projetopoo.petcare.exception.EntidadeNaoEncontradaException;
import br.com.projetopoo.petcare.exception.PersistenciaException;
import br.com.projetopoo.petcare.exception.ValidacaoException;
import br.com.projetopoo.petcare.model.Agendamento;
import br.com.projetopoo.petcare.model.Cliente;
import br.com.projetopoo.petcare.model.Pet;
import br.com.projetopoo.petcare.util.FileManager;

import java.util.List;

public class SistemaPetCare {
    private final ClienteDAO clienteDAO;
    private final PetDAO petDAO;
    private final AgendamentoDAO agendamentoDAO;
    private int proximoIdCliente;
    private int proximoIdPet;
    private int proximoIdAgendamento;

    public SistemaPetCare() throws PersistenciaException {
        FileManager fileManager = new FileManager("data");
        this.clienteDAO = new ClienteDAO(fileManager);
        this.petDAO = new PetDAO(fileManager, clienteDAO);
        this.agendamentoDAO = new AgendamentoDAO(fileManager, clienteDAO, petDAO);
        atualizarProximosIds();
    }

    public Cliente cadastrarCliente(String nome, String telefone, String email) throws ValidacaoException, PersistenciaException {
        validarTextoObrigatorio(nome, "Nome do cliente");
        validarTextoObrigatorio(telefone, "Telefone do cliente");
        validarTextoObrigatorio(email, "Email do cliente");

        Cliente cliente = new Cliente(proximoIdCliente, nome.trim(), telefone.trim(), email.trim());
        clienteDAO.criar(cliente);
        proximoIdCliente++;
        return cliente;
    }

    public Pet cadastrarPet(String nome, String especie, String raca, int idade, int idCliente)
            throws ValidacaoException, EntidadeNaoEncontradaException, PersistenciaException {
        validarTextoObrigatorio(nome, "Nome do pet");
        validarTextoObrigatorio(especie, "Espécie do pet");
        validarTextoObrigatorio(raca, "Raça do pet");
        validarIdade(idade);

        Cliente dono = buscarClienteObrigatorio(idCliente);
        Pet pet = new Pet(proximoIdPet, nome.trim(), especie.trim(), raca.trim(), idade, dono);
        petDAO.criar(pet);
        dono.adicionarPet(pet);
        proximoIdPet++;
        return pet;
    }

    public Agendamento agendarServico(int idCliente, int idPet, String servico, String data, String horario)
            throws ValidacaoException, EntidadeNaoEncontradaException, PersistenciaException {
        validarTextoObrigatorio(servico, "Serviço");
        validarTextoObrigatorio(data, "Data do agendamento");
        validarTextoObrigatorio(horario, "Horário do agendamento");

        Cliente cliente = buscarClienteObrigatorio(idCliente);
        Pet pet = buscarPetObrigatorio(idPet);

        if (pet.getDono().getId() != cliente.getId()) {
            throw new ValidacaoException("O pet informado não pertence ao cliente selecionado.");
        }

        Agendamento agendamento = new Agendamento(proximoIdAgendamento, cliente, pet, servico.trim(), data.trim(), horario.trim());
        agendamentoDAO.criar(agendamento);
        proximoIdAgendamento++;
        return agendamento;
    }

    public Cliente buscarClientePorId(int id) {
        return clienteDAO.buscarPorId(id);
    }

    public Pet buscarPetPorId(int id) {
        return petDAO.buscarPorId(id);
    }

    public List<Cliente> getClientes() {
        return clienteDAO.listarTodos();
    }

    public List<Pet> getPets() {
        return petDAO.listarTodos();
    }

    public List<Agendamento> getAgendamentos() {
        return agendamentoDAO.listarTodos();
    }

    private Cliente buscarClienteObrigatorio(int id) throws EntidadeNaoEncontradaException {
        Cliente cliente = clienteDAO.buscarPorId(id);
        if (cliente == null) {
            throw new EntidadeNaoEncontradaException("Cliente com ID " + id + " não encontrado.");
        }
        return cliente;
    }

    private Pet buscarPetObrigatorio(int id) throws EntidadeNaoEncontradaException {
        Pet pet = petDAO.buscarPorId(id);
        if (pet == null) {
            throw new EntidadeNaoEncontradaException("Pet com ID " + id + " não encontrado.");
        }
        return pet;
    }

    private void validarTextoObrigatorio(String texto, String campo) throws ValidacaoException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new ValidacaoException(campo + " é obrigatório.");
        }
    }

    private void validarIdade(int idade) throws ValidacaoException {
        if (idade < 0) {
            throw new ValidacaoException("A idade do pet não pode ser negativa.");
        }
    }

    private void atualizarProximosIds() {
        this.proximoIdCliente = clienteDAO.gerarProximoId();
        this.proximoIdPet = petDAO.gerarProximoId();
        this.proximoIdAgendamento = agendamentoDAO.gerarProximoId();
    }
}
