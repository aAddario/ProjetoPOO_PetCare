package br.com.projetopoo.petcare.model;

public class Pet {
    private int id;
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private Cliente dono;

    public Pet(int id, String nome, String especie, String raca, int idade, Cliente dono) {
        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.dono = dono;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Cliente getDono() {
        return dono;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Espécie: " + especie + " | Raça: " + raca +
                " | Idade: " + idade + " | Dono: " + dono.getNome();
    }
}
