# Requisitos Funcionais - PetCare

## Domínio definido
Sistema simples de gerenciamento de petshop, permitindo cadastrar clientes, cadastrar pets e agendar serviços como banho, tosa e consulta.

## Requisitos funcionais

| Código | Requisito Funcional | Descrição |
|---|---|---|
| RF01 | Cadastrar cliente | O sistema deve permitir cadastrar cliente com nome, telefone e e-mail. |
| RF02 | Listar clientes | O sistema deve permitir visualizar todos os clientes cadastrados. |
| RF03 | Cadastrar pet | O sistema deve permitir cadastrar um pet com nome, espécie, raça e idade, vinculado a um cliente. |
| RF04 | Listar pets | O sistema deve permitir visualizar todos os pets cadastrados. |
| RF05 | Agendar serviço | O sistema deve permitir criar agendamento para um pet de um cliente, informando serviço, data e horário. |
| RF06 | Listar agendamentos | O sistema deve permitir visualizar todos os agendamentos cadastrados. |
| RF07 | Validar vínculo pet/cliente | O sistema deve impedir agendamento caso o pet não pertença ao cliente informado. |
| RF08 | Encerrar sistema | O sistema deve permitir sair do menu principal. |

## Regras simples

- Um cliente pode ter vários pets.
- Um pet pertence a apenas um cliente.
- Um agendamento deve estar ligado a um cliente e a um pet.
- Os dados ficam salvos apenas em memória enquanto o programa está aberto.
