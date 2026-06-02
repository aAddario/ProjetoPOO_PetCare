# Projeto POO - PetCare

## Resumo

Projeto simples de Programação Orientada a Objetos em Java para gerenciamento de petshop.

O sistema possui cadastro de clientes, cadastro de pets e agendamento de serviços usando uma interface de texto com menus e `Scanner`.

## Equipe

- Ricardo Oliveira Addario

## Domínio

Petshop / agendamento de serviços para pets.

## Pacotes do projeto

```text
br.com.projetopoo.petcare.app        -> classe Main
br.com.projetopoo.petcare.model      -> classes de modelo
br.com.projetopoo.petcare.dao        -> classes DAO com CRUD e persistência em arquivo
br.com.projetopoo.petcare.exception  -> exceções personalizadas do sistema
br.com.projetopoo.petcare.service    -> regras de negócio do sistema
br.com.projetopoo.petcare.ui         -> menu de texto usando Scanner
br.com.projetopoo.petcare.util       -> FileManager para leitura e escrita dos arquivos
```

## Classes principais

- `Cliente`: representa o cliente do petshop.
- `Pet`: representa o animal de estimação vinculado a um cliente.
- `Agendamento`: representa um serviço agendado para um pet.
- `ClienteDAO`, `PetDAO` e `AgendamentoDAO`: fazem CRUD e salvam/carregam dados em arquivos.
- `FileManager`: centraliza leitura e escrita de arquivos na pasta `data/`.
- `SistemaPetCare`: controla as regras de cadastro e agendamento.
- `Menu`: interface textual do sistema.
- `Main`: classe inicial do projeto.

## Requisitos da 3ª unidade atendidos

### Tratamento de exceções

- Uso de `throws` nos métodos que podem falhar, principalmente na camada `service`, `dao` e `FileManager`.
- Uso de `try/catch/finally` no `Main`, no `Menu` e no `FileManager`.
- Uso de `throw` para disparar erros de validação e entidades não encontradas.
- Mensagens personalizadas para erros, como cliente não encontrado, pet não encontrado, dados obrigatórios e erro de arquivo.
- Exceções próprias:
  - `PetCareException`
  - `ValidacaoException`
  - `EntidadeNaoEncontradaException`
  - `PersistenciaException`

### Leitura e escrita de arquivo

A aplicação salva os dados na pasta `data/`:

```text
data/clientes.txt
data/pets.txt
data/agendamentos.txt
```

Quando o programa é executado novamente, os DAOs carregam esses arquivos e recuperam os dados já cadastrados.

### DAO

Existe uma classe DAO para cada modelo persistido:

- `ClienteDAO`
- `PetDAO`
- `AgendamentoDAO`

Cada DAO possui métodos de CRUD (`criar`, `listarTodos`, `buscarPorId`, `atualizar`, `remover`) e também é responsável por salvar e carregar os dados do arquivo correspondente.

## Como executar pelo terminal

Entre na pasta do projeto e execute:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.com.projetopoo.petcare.app.Main
```
