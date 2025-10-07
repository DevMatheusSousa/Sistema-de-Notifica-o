package org.example;

public class GerenciadorNotificacoes implements ServicoEnvio{

    @Override
    public void enviarNotificacao(Notificacao notificacao, String destinatario, String mensagem) {
        System.out.println("Gerenciador: Preparando para enviar notificação do tipo '" + notificacao.getTipo()
        + "'...");
        notificacao.enviar(destinatario, mensagem);
        System.out.println("Gerenciador: Notificação enviada com sucesso!");
    }
}
