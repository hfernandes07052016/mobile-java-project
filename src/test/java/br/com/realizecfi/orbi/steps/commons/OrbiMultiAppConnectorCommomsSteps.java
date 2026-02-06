package br.com.realizecfi.orbi.steps.commons;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.AuthenticationService;
import br.com.realizecfi.orbi.base.datasource.cards.OrbiMultiAppConnectorService;
import io.cucumber.java.pt.Dado;

public class OrbiMultiAppConnectorCommomsSteps extends OrbiMultiAppConnectorService {

    private static final String PROPERTIE_EXTERNAL_ACCOUNT_ID_MULTIAPP = "external_account_id_multiapp";
    private OrbiMultiAppConnectorService orbiMultiAppConnectorService;

    private String externalAccountId;

    private String cardId;

    private AuthenticationService authenticationService;

    public OrbiMultiAppConnectorCommomsSteps() {
        orbiMultiAppConnectorService = new OrbiMultiAppConnectorService();
        externalAccountId = propertiesUtil.getPropertyByName(PROPERTIE_EXTERNAL_ACCOUNT_ID_MULTIAPP);
    }

    @Dado("que possuo o cartao fisico multiplo bloqueado por tentativa incorreta de senha")
    public void quePossuoOCartaoFisicoMultiploBloqueadoPorTentativaIncorretaDeSenha() {
        authenticationService = new AuthenticationService();
        AppiumDriverManager.shared().setRequest(authenticationService.getAccessTokenBackEnd());

        cardId = orbiMultiAppConnectorService.getActiveCardId(externalAccountId);

        orbiMultiAppConnectorService.blockcardByIncorrectPassword(cardId);
    }
}
