package br.com.projetopoo.petcare.model;

public class Agendamento {
    private int id;
    private Cliente cliente;
    private Pet pet;
    private String servico;
    private String data;
    private String horario;
    private String status;

    public Agendamento(int id, Cliente cliente, Pet pet, String servico, String data, String horario) {
        this.id = id;
        this.cliente = cliente;
        this.pet = pet;
        this.servico = servico;
        this.data = data;
        this.horario = horario;
        this.status = "Agendado";
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Pet getPet() {
        return pet;
    }

    public String getServico() {
        return servico;
    }

    public void setServico(String servico) {
        this.servico = servico;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Cliente: " + cliente.getNome() + " | Pet: " + pet.getNome() +
                " | Serviço: " + servico + " | Data: " + data + " | Horário: " + horario +
                " | Status: " + status;
    }
}
