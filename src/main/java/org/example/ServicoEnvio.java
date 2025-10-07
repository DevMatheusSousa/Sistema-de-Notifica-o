package org.example;

// ServicoEnvio.java (Interface)
// Esta interface é para quem *envia* as notificações, não para a notificação em si.
public interface ServicoEnvio{
    void enviarNotificacao(Notificacao notificacao, String destinatario, String mensagem);
}
