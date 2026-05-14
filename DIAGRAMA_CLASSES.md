# Diagrama de Classes - PetCare

Copie o código abaixo em um editor Mermaid ou use como base para montar no Visual Paradigm.

```mermaid
classDiagram
    direction LR

    class Cliente {
        -int id
        -String nome
        -String telefone
        -String email
        -List pets
        +Cliente(id, nome, telefone, email)
        +adicionarPet(pet)
        +getId()
        +getNome()
        +toString()
    }

    class Pet {
        -int id
        -String nome
        -String especie
        -String raca
        -int idade
        -Cliente dono
        +Pet(id, nome, especie, raca, idade, dono)
        +getId()
        +getNome()
        +getDono()
        +toString()
    }

    class Agendamento {
        -int id
        -Cliente cliente
        -Pet pet
        -String servico
        -String data
        -String horario
        -String status
        +Agendamento(id, cliente, pet, servico, data, horario)
        +getId()
        +getCliente()
        +getPet()
        +toString()
    }

    class SistemaPetCare {
        -List clientes
        -List pets
        -List agendamentos
        -int proximoIdCliente
        -int proximoIdPet
        -int proximoIdAgendamento
        +cadastrarCliente(nome, telefone, email)
        +cadastrarPet(nome, especie, raca, idade, idCliente)
        +agendarServico(idCliente, idPet, servico, data, horario)
        +buscarClientePorId(id)
        +buscarPetPorId(id)
    }

    class Menu {
        -Scanner scanner
        -SistemaPetCare sistema
        +iniciar()
        -cadastrarCliente()
        -cadastrarPet()
        -agendarServico()
        -listarClientes()
        -listarPets()
        -listarAgendamentos()
    }

    Cliente "1" --> "0..*" Pet : possui
    Cliente "1" --> "0..*" Agendamento : realiza
    Pet "1" --> "0..*" Agendamento : participa
    SistemaPetCare --> Cliente : gerencia
    SistemaPetCare --> Pet : gerencia
    SistemaPetCare --> Agendamento : gerencia
    Menu --> SistemaPetCare : usa
```
