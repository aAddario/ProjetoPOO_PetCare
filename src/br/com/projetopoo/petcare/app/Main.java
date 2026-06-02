package br.com.projetopoo.petcare.app;

import br.com.projetopoo.petcare.exception.PetCareException;
import br.com.projetopoo.petcare.ui.Menu;

public class Main {
    public static void main(String[] args) {
        try {
            Menu menu = new Menu();
            menu.iniciar();
        } catch (PetCareException erro) {
            System.out.println("Erro ao iniciar o PetCare: " + erro.getMessage());
        } finally {
            System.out.println("Programa finalizado.");
        }
    }
}
