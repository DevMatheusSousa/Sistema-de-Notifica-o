package org.example;

public class SMSNotificacao extends NotificacaoBase{

    private String operadora;
    public SMSNotificacao(String remetente, String operadora) {
        super(remetente);
        this.operadora = operadora;
    }


    @Override
    public void enviar(String destinatario, String mensagem){
        // Lógica real de envio de SMS
        System.out.println("Enviando SMS via '" + operadora + "' de '" + remetente + "' para '" + destinatario + "': " + mensagem );
        logEnvio(destinatario, mensagem);
    }

    @Override
    public String getTipo() {
        return "SMS";
    }
}
