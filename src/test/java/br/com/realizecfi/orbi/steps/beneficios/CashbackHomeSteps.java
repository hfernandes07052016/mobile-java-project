package br.com.realizecfi.orbi.steps.beneficios;

import br.com.realizecfi.orbi.screens.beneficios.CashbackHomeScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class CashbackHomeSteps {
    private final CashbackHomeScreen cashbackHomeScreen;

    public CashbackHomeSteps() {
        cashbackHomeScreen = new CashbackHomeScreen();
    }

    @Quando("clico no botao do menu Beneficios")
    public void clicoNoBotaoDoMenuBeneficios() {
        cashbackHomeScreen.clickOnMenuBenefits();
    }

    @E("clico no parceiro disponivel na home")
    public void clicoNoParceiroDisponivelNaHome() {
        cashbackHomeScreen.clickOnPartnerStoreHome();
    }

    @Entao("clico no botao continuar para loja")
    public void clicoNoBotaoContinuarParaLoja() {
        cashbackHomeScreen.clickOnGoPartnerStore();
    }

    @E("clico no botao Ver todas as lojas")
    public void clicoNoBotaoVerTodasAsLojas() {
        cashbackHomeScreen.clickOnSeeAllPartnerStores();
    }

    @E("clico no parceiro disponivel em Maiores Cashbacks")
    public void clicoNoParceiroDisponivelEmMaioresCashbacks() {
        cashbackHomeScreen.clickOnBiggestPartnerCashback();
    }

    @E("clico no parceiro disponivel em Categorias")
    public void clicoNoParceiroDisponivelEmCategorias() {
        cashbackHomeScreen.clickOnBiggestPartnerCashback();
    }

    @E("clico no botao Ver cashback")
    public void clicoNoBotaoVerCashback() {
        cashbackHomeScreen.clickOnCheckMyCashback(); }

    @Entao("valido que estou na tela de cashback da conta")
    public void validoQueEstouNaTelaDeCashbackDaConta() {
        cashbackHomeScreen.istxtSaldoEmCashbackDisplayed();
        cashbackHomeScreen.istxtAwaitingReleaseDisplayed();
        cashbackHomeScreen.istxtExtractCashbackDisplayed(); }

    @Entao("clico no botao Quero entender melhor")
    public void clicoNoBotaoQueroEntenderMelhor() {
        cashbackHomeScreen.clickOnNeedToKnow();
    }

    @Entao("clico no botao Saiba os cashbacks por categoria")
    public void clicoNoBotaoSaibaOsCashbacksPorCategoria() {
        cashbackHomeScreen.clickOnCashbackCategorie();
    }

    @E("visualizo a mensagem que ainda nao possuo cashback")
    public void visualizoAMensagemQueAindaNaoPossuoCashback() {
        Assert.assertTrue(cashbackHomeScreen.istxtHeaderCashbackometroHomeDisplayed());
        Assert.assertTrue(cashbackHomeScreen.istxtNoCashbackHistoryDisplayed());
    }

    @E("clico no banner Veloe")
    public void clicoNoBannerVeloe() {
        cashbackHomeScreen.clickOnBannerVeloe(); }

    @E("verifico que a mensagem de solicitacao enviada e exibida")
    public void verificoQueAMensagemDeSolicitacaoEnviadaEExibida() {
        Assert.assertTrue(cashbackHomeScreen.isTxtRequestSendDisplayed());
    }

    @Entao("clico no botao do site da Veloe e sou redirecionado para a pagina principal")
    public void clicoNoBotaoDoSiteDaVeloeESouRedirecionado() {
        cashbackHomeScreen.clickOnSiteVeloe(); }

    @E("verifico que a mensagem de possui cadastro e exibida")
    public void verificoQueAMensagemDePossuiCadastroEExibida() {
        Assert.assertTrue(cashbackHomeScreen.isTxtHaveRegistrationDisplayed());
    }

    @E("clico no botao para fechar o modal")
    public void clicoNoBotaoParaFecharOModal() {
        cashbackHomeScreen.clickOnCloseModal();
    }

    @E("clico no menu do Orbi Bank Shop")
    public void clicoNoMenuDoOrbiBankShop() {
        cashbackHomeScreen.clickOnMenuOrbiBankShop();
    }

    @E("clico no botao Ver Tudo do Orbi Bank Shop")
    public void clicoNoBotaoVerTudoDoOrbiBankShop() {
        cashbackHomeScreen.clickOnBntVerTudoOrbiBankShop();
    }

    @E("clico no banner do Orbi Bank Shop")
    public void clicoNoBannerDoOrbiBankShop() {
        cashbackHomeScreen.clickOnBannerOrbiBankShop();
    }

    @Entao("verifico que a tela do Orbi Bank Shop foi exibida")
    public void verificoQueATelaDoOrbiBankShopFoiExibida() {
        Assert.assertTrue(cashbackHomeScreen.isTxtBannerEnvBravium());
    }

    @E("clico no botao para fechar o carrossel de boas vindas")
    public void clicoNoBotaoParaFecharOCarrosselDeBoasVindas() {
        cashbackHomeScreen.clickOnCarousel(); }
}
