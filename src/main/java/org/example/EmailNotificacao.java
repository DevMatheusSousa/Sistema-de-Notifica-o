package org.example;

public class EmailNotificacao extends NotificacaoBase{
    private String assuntoPadrao;


    public EmailNotificacao(String remetente, String assuntoPadrao){
        super(remetente);
        this.assuntoPadrao = assuntoPadrao;
    }


    @Override
    public void enviar(String destinatario, String mensagem){
        // Lógica real de envio de e-mail
        System.out.println("Enviando E-mail de '" + remetente + "' para '" + destinatario + "' com assunto '" + assuntoPadrao + "': " + mensagem);
        logEnvio(destinatario, mensagem);
    }

    public String getTipo(){
        return  "Email";
    }
}
