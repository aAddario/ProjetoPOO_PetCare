package br.com.projetopoo.petcare.dao;

import br.com.projetopoo.petcare.exception.EntidadeNaoEncontradaException;
import br.com.projetopoo.petcare.exception.PersistenciaException;
import br.com.projetopoo.petcare.model.Cliente;
import br.com.projetopoo.petcare.model.Pet;
import br.com.projetopoo.petcare.util.FileManager;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class PetDAO {
    private static final String ARQUIVO = "pets.txt";

    private final FileManager fileManager;
    private final ClienteDAO clienteDAO;
    private final List<Pet> pets;

    public PetDAO(FileManager fileManager, ClienteDAO clienteDAO) throws PersistenciaException {
        this.fileManager = fileManager;
        this.clienteDAO = clienteDAO;
        this.pets = new ArrayList<>();
        carregar();
    }

    public Pet criar(Pet pet) throws PersistenciaException {
        pets.add(pet);
        salvar();
        return pet;
    }

    public List<Pet> listarTodos() {
        return new ArrayList<>(pets);
    }

    public Pet buscarPorId(int id) {
        for (Pet pet : pets) {
            if (pet.getId() == id) {
                return pet;
            }
        }
        return null;
    }

    public void atualizar(Pet petAtualizado) throws EntidadeNaoEncontradaException, PersistenciaException {
        for (int indice = 0; indice < pets.size(); indice++) {
            if (pets.get(indice).getId() == petAtualizado.getId()) {
                pets.set(indice, petAtualizado);
                salvar();
                return;
            }
        }

        throw new EntidadeNaoEncontradaException("Pet com ID " + petAtualizado.getId() + " não foi encontrado para atualização.");
    }

    public void remover(int id) throws EntidadeNaoEncontradaException, PersistenciaException {
        Pet pet = buscarPorId(id);
        if (pet == null) {
            throw new EntidadeNaoEncontradaException("Pet com ID " + id + " não foi encontrado para remoção.");
        }

        pets.remove(pet);
        salvar();
    }

    public int gerarProximoId() {
        int maiorId = 0;
        for (Pet pet : pets) {
            if (pet.getId() > maiorId) {
                maiorId = pet.getId();
            }
        }
        return maiorId + 1;
    }

    private void carregar() throws PersistenciaException {
        pets.clear();
        List<String> linhas = fileManager.lerLinhas(ARQUIVO);

        for (String linha : linhas) {
            try {
                Pet pet = converterLinhaParaPet(linha);
                pets.add(pet);
                pet.getDono().adicionarPet(pet);
            } catch (RuntimeException erro) {
                throw new PersistenciaException("Linha inválida no arquivo " + ARQUIVO + ": " + linha, erro);
            }
        }
    }

    private void salvar() throws PersistenciaException {
        List<String> linhas = new ArrayList<>();
        for (Pet pet : pets) {
            linhas.add(converterPetParaLinha(pet));
        }
        fileManager.escreverLinhas(ARQUIVO, linhas);
    }

    private String converterPetParaLinha(Pet pet) {
        return pet.getId() + ";" +
                codificar(pet.getNome()) + ";" +
                codificar(pet.getEspecie()) + ";" +
                codificar(pet.getRaca()) + ";" +
                pet.getIdade() + ";" +
                pet.getDono().getId();
    }

    private Pet converterLinhaParaPet(String linha) {
        String[] partes = linha.split(";", -1);
        if (partes.length != 6) {
            throw new IllegalArgumentException("Quantidade de campos inválida para pet.");
        }

        int id = Integer.parseInt(partes[0]);
        String nome = decodificar(partes[1]);
        String especie = decodificar(partes[2]);
        String raca = decodificar(partes[3]);
        int idade = Integer.parseInt(partes[4]);
        int idDono = Integer.parseInt(partes[5]);

        Cliente dono = clienteDAO.buscarPorId(idDono);
        if (dono == null) {
            throw new IllegalArgumentException("Dono do pet não encontrado. ID do dono: " + idDono);
        }

        return new Pet(id, nome, especie, raca, idade, dono);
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
