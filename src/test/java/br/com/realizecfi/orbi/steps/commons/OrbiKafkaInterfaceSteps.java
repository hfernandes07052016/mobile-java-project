package br.com.realizecfi.orbi.steps.commons;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.OrbiKafkaInterfaceService;
import br.com.realizecfi.orbi.screens.onboarding.CadastralUpdateScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

import java.io.IOException;

public class OrbiKafkaInterfaceSteps {

    private static final String ORBI_PROPOSAL_ANALYSED_EVENTS = "ORBI_PROPOSAL_ANALYSED_EVENTS";
    private static final String PROPOSAL_ANALYSED = "PROPOSAL_ANALYSED";

    CadastralUpdateScreen cadastralUpdateScreen;
    OrbiKafkaInterfaceService orbiKafkaInterfaceService;

    public OrbiKafkaInterfaceSteps() throws IOException {
        this.orbiKafkaInterfaceService = new OrbiKafkaInterfaceService();
        cadastralUpdateScreen = new CadastralUpdateScreen();
    }

    @Quando("limpo na api do kafka o Grupo {string} e Topico {string}")
    @Quando("consulto na api do kafka o Grupo {string} e Topico {string}")
    public void consultoNaApiDoKafkaOGrupoETopico(String group, String topic) {
        AppiumDriverManager.shared().setResponse(
                orbiKafkaInterfaceService.getKafkaConsumer(group, topic));
    }

    @Entao("envio a proposta com status {string} no topico de propostas analisadas do kafka")
    public void inserirAnaliseProposta(String status) throws InterruptedException {
        AppiumDriverManager.shared().setResponse(orbiKafkaInterfaceService
                .insertProposalAnalysis(status, PROPOSAL_ANALYSED, ORBI_PROPOSAL_ANALYSED_EVENTS));
        cadastralUpdateScreen.waitPollingForAprrovedProposal();
    }

    @Entao("envio a proposta com status {string} no topico de propostas analisadas do kafka com mock")
    public void inserirAnalisePropostaSemMock(String status) throws InterruptedException {
        if (!cadastralUpdateScreen.validateAccountAprovedScreenMultipleCard()) {
            AppiumDriverManager.shared().setResponse(orbiKafkaInterfaceService
                    .insertProposalAnalysis(status, PROPOSAL_ANALYSED, ORBI_PROPOSAL_ANALYSED_EVENTS));
            cadastralUpdateScreen.waitPollingForAprrovedProposal();
        }
    }
}
