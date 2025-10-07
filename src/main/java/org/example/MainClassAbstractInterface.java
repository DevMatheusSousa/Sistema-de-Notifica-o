package org.example;

import java.util.ArrayList;
import java.util.List;

public class MainClassAbstractInterface {
    public static void main(String[] args) {
        EmailNotificacao emailNotificacao = new EmailNotificacao("noreply@empresa.com", "Atualização Importante");
        SMSNotificacao smsNotificacao = new SMSNotificacao("Empresa Internet Movel", "Claro");

        GerenciadorNotificacoes gerenciadorNotificacoes = new GerenciadorNotificacoes();

        System.out.println("\\n--- Teste de Envio de Email ---");
        gerenciadorNotificacoes.enviarNotificacao(emailNotificacao, "cliente@gmail.com", "Sua fatura está disponível.");

        System.out.println(" ");

        System.out.println("\\n--- Teste de Envio de SMS ---");
        gerenciadorNotificacoes.enviarNotificacao(smsNotificacao, "+5511987654321", "Seu pedido #123 foi enviado!");

        System.out.println(" ");

        // Podemos ter uma lista de notificações e enviá-las de forma polimórfica
        List<Notificacao> notificacoesParaEnviar = new ArrayList<>();
        notificacoesParaEnviar.add(new EmailNotificacao("suporte@empresa.com", "Problema Técnico"));
        notificacoesParaEnviar.add(new SMSNotificacao("Alertas", "Vivo"));

        System.out.println("\\n--- Envio em Massa ---");
        for (Notificacao notificacoes : notificacoesParaEnviar){
            gerenciadorNotificacoes.enviarNotificacao(notificacoes, "contato@exemplo.com", "Mensagem de test em massa.");
        }
    }
}
