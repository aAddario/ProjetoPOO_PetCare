package br.com.projetopoo.petcare.util;

import br.com.projetopoo.petcare.exception.PersistenciaException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final Path diretorioBase;

    public FileManager(String diretorioBase) throws PersistenciaException {
        this.diretorioBase = Paths.get(diretorioBase);
        criarDiretorioSeNecessario();
    }

    public List<String> lerLinhas(String nomeArquivo) throws PersistenciaException {
        Path arquivo = diretorioBase.resolve(nomeArquivo);
        List<String> linhas = new ArrayList<>();
        BufferedReader leitor = null;

        try {
            if (!Files.exists(arquivo)) {
                return linhas;
            }

            leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8);
            String linha;
            while ((linha = leitor.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    linhas.add(linha);
                }
            }
            return linhas;
        } catch (IOException erro) {
            throw new PersistenciaException("Não foi possível ler o arquivo " + arquivo + ".", erro);
        } finally {
            if (leitor != null) {
                try {
                    leitor.close();
                } catch (IOException erro) {
                    System.out.println("Aviso: não foi possível fechar o leitor do arquivo " + arquivo + ".");
                }
            }
        }
    }

    public void escreverLinhas(String nomeArquivo, List<String> linhas) throws PersistenciaException {
        criarDiretorioSeNecessario();
        Path arquivo = diretorioBase.resolve(nomeArquivo);
        BufferedWriter escritor = null;

        try {
            escritor = Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8);
            for (String linha : linhas) {
                escritor.write(linha);
                escritor.newLine();
            }
        } catch (IOException erro) {
            throw new PersistenciaException("Não foi possível escrever no arquivo " + arquivo + ".", erro);
        } finally {
            if (escritor != null) {
                try {
                    escritor.close();
                } catch (IOException erro) {
                    System.out.println("Aviso: não foi possível fechar o escritor do arquivo " + arquivo + ".");
                }
            }
        }
    }

    private void criarDiretorioSeNecessario() throws PersistenciaException {
        try {
            Files.createDirectories(diretorioBase);
        } catch (IOException erro) {
            throw new PersistenciaException("Não foi possível criar a pasta de dados " + diretorioBase + ".", erro);
        }
    }

    public Path getDiretorioBase() {
        return diretorioBase;
    }
}
