package br.com.realizecfi.orbi.steps.hangout;

import br.com.realizecfi.orbi.screens.hangout.AssistantVirtualScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;

import java.io.IOException;

public class AssistantVirtualSteps {
    private AssistantVirtualScreen assistantVirtualScreen;

    public AssistantVirtualSteps() {
        assistantVirtualScreen = new AssistantVirtualScreen();
    }

    @Quando("envio a mensagem {string}")
    @E("validados as respostas quero resetar a conversa {string}")
    public void envioMensagem(String text) throws InterruptedException {
        assistantVirtualScreen.sendMessage(text);
    }

    @E("clico no botao {string} no assistente virtual")
    public void clicoBotao(String button) throws IOException {
        assistantVirtualScreen.sendMessageButton(button);
    }

    @Entao("verifico as respostas do cliente {string} com {string}")
    @E("valido a outra resposta de {string}")
    public void verificarMensagem(String user, String text) throws IOException {
        assistantVirtualScreen.getMessage(user, text);
    }

    @E("valido se o video esta aparecendo")
    public void esperoOVideoAparecer() {
        assistantVirtualScreen.viewerVideo();
    }

    @E("valido o encerramento do chat")
    public void validoAMensagenDeFinalizacaoDaConversa() {
        assistantVirtualScreen.endofconversation();
    }

    @Entao("valido o card de deposito")
    public void validoSeOCardDeDepositoEstaAparecendo() {
        assistantVirtualScreen.depositCard();
    }

    @Então("valido o card de cadastro de chave pix")
    public void validoOCardDeCadastroDeChavePix() {
        assistantVirtualScreen.depositCard();
    }

    @Entao("clico no botao de voltar")
    public void clicoNoBotaoDeVoltar() {
        assistantVirtualScreen.botaovoltar();
    }

    @Entao("valido o card de cadastro chave Pix")
    public void validoOCardDeCadastroChavePix() {
        assistantVirtualScreen.registrationPixCard();
    }
}
