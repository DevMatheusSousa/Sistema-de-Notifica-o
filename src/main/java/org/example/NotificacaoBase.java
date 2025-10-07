package org.example;
//por que a classe abstrata quando implementa uma interface nao e obrigado a implementa os metodos?
//Porque uma classe abstrata não é obrigada a implementar os métodos de uma interface, já que ela não pode ser instanciada diretamente.?
//Ou seja, o compilador permite que ela deixe a responsabilidade da implementação dos métodos da interface para as subclasses concretas (as que não são abstratas).
//A classe abstrata não precisa implementar os métodos da interface porque ela não é usada diretamente. Só as classes normais (que criam objetos) precisam implementar tudo.
public abstract class NotificacaoBase implements Notificacao{
    protected String remetente;

    public NotificacaoBase(String remetente){
        this.remetente = remetente;
    }

    //Método concreto: implementado o logEnvio da interface

    public void logEnvio(String destinatario, String mensagem){
        System.out.println("[" + getTipo() + "] Enviador por " + remetente + " para " + destinatario + ": \\" + mensagem + "\\");
    }

    // O método enviar() ainda é abstrato, pois cada tipo de notificação tem sua lógica específica
    // O método getTipo() também é abstrato, forçando subclasses a definir seu tipo
}
