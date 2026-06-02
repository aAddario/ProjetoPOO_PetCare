package br.com.projetopoo.petcare.exception;

public class PersistenciaException extends PetCareException {
    public PersistenciaException(String mensagem) {
        super(mensagem);
    }

    public PersistenciaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
