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
br.com.projetopoo.petcare.app      -> classe Main
br.com.projetopoo.petcare.model    -> classes de modelo
br.com.projetopoo.petcare.service  -> regras e listas em memória
br.com.projetopoo.petcare.ui       -> menu de texto usando Scanner
```

## Classes principais

- `Cliente`: representa o cliente do petshop.
- `Pet`: representa o animal de estimação vinculado a um cliente.
- `Agendamento`: representa um serviço agendado para um pet.
- `SistemaPetCare`: controla os cadastros e agendamentos.
- `Menu`: interface textual do sistema.
- `Main`: classe inicial do projeto.

## Como executar pelo terminal

Entre na pasta do projeto e execute:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.com.projetopoo.petcare.app.Main
```


