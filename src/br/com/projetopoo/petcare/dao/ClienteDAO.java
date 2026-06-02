package br.com.projetopoo.petcare.dao;

import br.com.projetopoo.petcare.exception.EntidadeNaoEncontradaException;
import br.com.projetopoo.petcare.exception.PersistenciaException;
import br.com.projetopoo.petcare.model.Cliente;
import br.com.projetopoo.petcare.util.FileManager;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class ClienteDAO {
    private static final String ARQUIVO = "clientes.txt";

    private final FileManager fileManager;
    private final List<Cliente> clientes;

    public ClienteDAO(FileManager fileManager) throws PersistenciaException {
        this.fileManager = fileManager;
        this.clientes = new ArrayList<>();
        carregar();
    }

    public Cliente criar(Cliente cliente) throws PersistenciaException {
        clientes.add(cliente);
        salvar();
        return cliente;
    }

    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes);
    }

    public Cliente buscarPorId(int id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    public void atualizar(Cliente clienteAtualizado) throws EntidadeNaoEncontradaException, PersistenciaException {
        for (int indice = 0; indice < clientes.size(); indice++) {
            if (clientes.get(indice).getId() == clienteAtualizado.getId()) {
                clientes.set(indice, clienteAtualizado);
                salvar();
                return;
            }
        }

        throw new EntidadeNaoEncontradaException("Cliente com ID " + clienteAtualizado.getId() + " não foi encontrado para atualização.");
    }

    public void remover(int id) throws EntidadeNaoEncontradaException, PersistenciaException {
        Cliente cliente = buscarPorId(id);
        if (cliente == null) {
            throw new EntidadeNaoEncontradaException("Cliente com ID " + id + " não foi encontrado para remoção.");
        }

        clientes.remove(cliente);
        salvar();
    }

    public int gerarProximoId() {
        int maiorId = 0;
        for (Cliente cliente : clientes) {
            if (cliente.getId() > maiorId) {
                maiorId = cliente.getId();
            }
        }
        return maiorId + 1;
    }

    private void carregar() throws PersistenciaException {
        clientes.clear();
        List<String> linhas = fileManager.lerLinhas(ARQUIVO);

        for (String linha : linhas) {
            try {
                clientes.add(converterLinhaParaCliente(linha));
            } catch (RuntimeException erro) {
                throw new PersistenciaException("Linha inválida no arquivo " + ARQUIVO + ": " + linha, erro);
            }
        }
    }

    private void salvar() throws PersistenciaException {
        List<String> linhas = new ArrayList<>();
        for (Cliente cliente : clientes) {
            linhas.add(converterClienteParaLinha(cliente));
        }
        fileManager.escreverLinhas(ARQUIVO, linhas);
    }

    private String converterClienteParaLinha(Cliente cliente) {
        return cliente.getId() + ";" +
                codificar(cliente.getNome()) + ";" +
                codificar(cliente.getTelefone()) + ";" +
                codificar(cliente.getEmail());
    }

    private Cliente converterLinhaParaCliente(String linha) {
        String[] partes = linha.split(";", -1);
        if (partes.length != 4) {
            throw new IllegalArgumentException("Quantidade de campos inválida para cliente.");
        }

        int id = Integer.parseInt(partes[0]);
        String nome = decodificar(partes[1]);
        String telefone = decodificar(partes[2]);
        String email = decodificar(partes[3]);
        return new Cliente(id, nome, telefone, email);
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
