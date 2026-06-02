package br.com.projetopoo.petcare.exception;

public class PetCareException extends Exception {
    public PetCareException(String mensagem) {
        super(mensagem);
    }

    public PetCareException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
