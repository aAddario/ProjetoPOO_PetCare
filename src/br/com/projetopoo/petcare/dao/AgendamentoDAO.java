package br.com.projetopoo.petcare.dao;

import br.com.projetopoo.petcare.exception.EntidadeNaoEncontradaException;
import br.com.projetopoo.petcare.exception.PersistenciaException;
import br.com.projetopoo.petcare.model.Agendamento;
import br.com.projetopoo.petcare.model.Cliente;
import br.com.projetopoo.petcare.model.Pet;
import br.com.projetopoo.petcare.util.FileManager;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class AgendamentoDAO {
    private static final String ARQUIVO = "agendamentos.txt";

    private final FileManager fileManager;
    private final ClienteDAO clienteDAO;
    private final PetDAO petDAO;
    private final List<Agendamento> agendamentos;

    public AgendamentoDAO(FileManager fileManager, ClienteDAO clienteDAO, PetDAO petDAO) throws PersistenciaException {
        this.fileManager = fileManager;
        this.clienteDAO = clienteDAO;
        this.petDAO = petDAO;
        this.agendamentos = new ArrayList<>();
        carregar();
    }

    public Agendamento criar(Agendamento agendamento) throws PersistenciaException {
        agendamentos.add(agendamento);
        salvar();
        return agendamento;
    }

    public List<Agendamento> listarTodos() {
        return new ArrayList<>(agendamentos);
    }

    public Agendamento buscarPorId(int id) {
        for (Agendamento agendamento : agendamentos) {
            if (agendamento.getId() == id) {
                return agendamento;
            }
        }
        return null;
    }

    public void atualizar(Agendamento agendamentoAtualizado) throws EntidadeNaoEncontradaException, PersistenciaException {
        for (int indice = 0; indice < agendamentos.size(); indice++) {
            if (agendamentos.get(indice).getId() == agendamentoAtualizado.getId()) {
                agendamentos.set(indice, agendamentoAtualizado);
                salvar();
                return;
            }
        }

        throw new EntidadeNaoEncontradaException("Agendamento com ID " + agendamentoAtualizado.getId() + " não foi encontrado para atualização.");
    }

    public void remover(int id) throws EntidadeNaoEncontradaException, PersistenciaException {
        Agendamento agendamento = buscarPorId(id);
        if (agendamento == null) {
            throw new EntidadeNaoEncontradaException("Agendamento com ID " + id + " não foi encontrado para remoção.");
        }

        agendamentos.remove(agendamento);
        salvar();
    }

    public int gerarProximoId() {
        int maiorId = 0;
        for (Agendamento agendamento : agendamentos) {
            if (agendamento.getId() > maiorId) {
                maiorId = agendamento.getId();
            }
        }
        return maiorId + 1;
    }

    private void carregar() throws PersistenciaException {
        agendamentos.clear();
        List<String> linhas = fileManager.lerLinhas(ARQUIVO);

        for (String linha : linhas) {
            try {
                agendamentos.add(converterLinhaParaAgendamento(linha));
            } catch (RuntimeException erro) {
                throw new PersistenciaException("Linha inválida no arquivo " + ARQUIVO + ": " + linha, erro);
            }
        }
    }

    private void salvar() throws PersistenciaException {
        List<String> linhas = new ArrayList<>();
        for (Agendamento agendamento : agendamentos) {
            linhas.add(converterAgendamentoParaLinha(agendamento));
        }
        fileManager.escreverLinhas(ARQUIVO, linhas);
    }

    private String converterAgendamentoParaLinha(Agendamento agendamento) {
        return agendamento.getId() + ";" +
                agendamento.getCliente().getId() + ";" +
                agendamento.getPet().getId() + ";" +
                codificar(agendamento.getServico()) + ";" +
                codificar(agendamento.getData()) + ";" +
                codificar(agendamento.getHorario()) + ";" +
                codificar(agendamento.getStatus());
    }

    private Agendamento converterLinhaParaAgendamento(String linha) {
        String[] partes = linha.split(";", -1);
        if (partes.length != 7) {
            throw new IllegalArgumentException("Quantidade de campos inválida para agendamento.");
        }

        int id = Integer.parseInt(partes[0]);
        int idCliente = Integer.parseInt(partes[1]);
        int idPet = Integer.parseInt(partes[2]);
        String servico = decodificar(partes[3]);
        String data = decodificar(partes[4]);
        String horario = decodificar(partes[5]);
        String status = decodificar(partes[6]);

        Cliente cliente = clienteDAO.buscarPorId(idCliente);
        Pet pet = petDAO.buscarPorId(idPet);

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente do agendamento não encontrado. ID do cliente: " + idCliente);
        }

        if (pet == null) {
            throw new IllegalArgumentException("Pet do agendamento não encontrado. ID do pet: " + idPet);
        }

        Agendamento agendamento = new Agendamento(id, cliente, pet, servico, data, horario);
        agendamento.setStatus(status);
        return agendamento;
    }

    private String codificar(String texto) {
        String textoSeguro = texto == null ? "" : texto;
        return Base64.getEncoder().encodeToString(textoSeguro.getBytes(StandardCharsets.UTF_8));
    }

    private String decodificar(String texto) {
        byte[] bytes = Base64.getDecoder().decode(texto);
        return new String(bytes, StandardCharsets.UTF_8);
    }
}
