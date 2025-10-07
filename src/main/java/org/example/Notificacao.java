package org.example;

//Notificacao
public interface Notificacao {

    //Método abstrato: define o contrato para enviar uma notificação
    void enviar(String destinatario, String mensagem);

    //Método abstrato: define o contrato para obter o tipo da notificação
    String getTipo();

    // Método default Pode ser usado para log genérico ou outras funcionalidades comuns
    default void logEnvio(String destinatario, String mensagem){
        System.out.println("[LOG] Notificação de " + getTipo() + " enviada para " + destinatario + ": \\" + mensagem + "\\");
    }
}
