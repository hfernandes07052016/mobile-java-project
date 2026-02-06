package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.screens.account.*;
import io.cucumber.java.pt.*;

public class TransferenciaP2PSteps {

    public static final String SCREEN_TRANSFERIR = "Transferir";
    public static final String SCREEN_CONTA = "Conta";
    public static final String BTN_TRANSF_CONTA_ORBI = "Transferir para conta Orbi";
    public static final String BTN_CONTINUAR = "Continuar";
    public static final String BTN_CONFIRMAR = "Confirmar";
    public static final String BTN_VER_COMPROVANTE = "Ver Comprovante";

    public String balance;
    public String valueTransf;

    private final ContaOrbiScreen contaOrbiScreen;
    private final TransferirScreen transferirScreen;
    private final TransferirDadosCpfScreen transferirDadosCpfScreen;
    private final ConferirDadosContaDestinoScreen conferirDadosContaDestinoScreen;
    private final InserirValorTransferenciaScreen inserirValorTransferenciaScreen;
    private final ConferirDadosTransferenciaScreen conferirDadosTransferenciaScreen;
    private final TransferenciaRealizadaScreen transferenciaRealizadaScreen;

    public TransferenciaP2PSteps() {
        contaOrbiScreen = new ContaOrbiScreen();
        transferirScreen = new TransferirScreen();
        transferirDadosCpfScreen = new TransferirDadosCpfScreen();
        conferirDadosContaDestinoScreen = new ConferirDadosContaDestinoScreen();
        inserirValorTransferenciaScreen = new InserirValorTransferenciaScreen();
        conferirDadosTransferenciaScreen = new ConferirDadosTransferenciaScreen();
        transferenciaRealizadaScreen = new TransferenciaRealizadaScreen();
    }

    @Entao("estou na tela de Conta")
    public void estouNaTelaDeConta() {
        contaOrbiScreen.validateAccount(SCREEN_CONTA);
    }

    @Entao("sera direcionada para a tela Transferir")
    public void seraDirecionadaParaATelaTransferir() {
        transferirScreen.validateTitleTransferir(SCREEN_TRANSFERIR);
    }

    @E("visualizo a opcao Transferir para conta Orbi")
    public void visualizoAOpcaoTransferirParaContaOrbi() {
        transferirScreen.validateDescBntTransferirContaOrbi(BTN_TRANSF_CONTA_ORBI);
    }

    @Quando("selecionar a opcao Transferir para conta Orbi")
    public void selecionarAOpcaoTransferirParaContaOrbi() {
        transferirScreen.clickOnTransferirContaOrbi();
    }

    @Entao("sera exibida a tela de consulta por CPF")
    public void seraExibidaATelaDeConsultaPorCPF() {
        transferirDadosCpfScreen.validateTitleInsiraCpf();
    }

    @E("um campo para inserir o CPF desejado")
    public void umCampoParaInserirOCPFDesejado() {
        transferirDadosCpfScreen.validateCpfVisible();
    }

    @Quando("digitar um CPF {string} na tela de transferencia")
    public void digitarUmCPFNaTelaDeTransferencia(String cpf) {
        transferirDadosCpfScreen.inputCpf(cpf);
    }

    @E("o botao Continuar da tela de transferencia esta habilitado")
    public void oBotaoContinuarDaTelaDeTransferenciaEstaHabilitado() {
        transferirDadosCpfScreen.validateDescBtnContinuar(BTN_CONTINUAR);
        transferirDadosCpfScreen.btnContinuarIsEnable();
    }

    @E("o botao Continuar da tela de transferencia esta desabilitado")
    public void oBotaoContinuarDaTelaDeTransferenciaEstaDesabilitado() {
        transferirDadosCpfScreen.validateDescBtnContinuar(BTN_CONTINUAR);
        transferirDadosCpfScreen.btnContinuarIsDisable();
    }

    @E("uma mensagem de {string} sera exibida abaixo do campo de consulta")
    public void umaMensagemDeSeraExibidaAbaixoDoCampoDeConsulta(String mensagem) {
        transferirDadosCpfScreen.validateMsgInvalidData(mensagem);
    }

    @E("uma caixa de texto com informacoes do erro sera exibida")
    public void umaCaixaDeTextoComInformacoesDoErroSeraExibida() {
        transferirDadosCpfScreen.alertInvalidDataIsEnable();
    }

    @E("apresenta a informacao de alerta {string}")
    @E("o texto apresentado e {string}")
    public void oTextoApresentadoE(String mensagem) {
        transferirDadosCpfScreen.validateMsgAlert(mensagem);
    }

    @E("clicar no botao Continuar da transferencia")
    public void clicarNoBotaoContinuarDaTransferencia() {
        transferirDadosCpfScreen.clickOnContinuar();
    }

    @Entao("e apresentada a mensagem {string}")
    public void eApresentadaAMensagem(String mensagem) {
        conferirDadosContaDestinoScreen.validateTitleTransferencia(mensagem);
    }

    @E("um componente com Nome {string}")
    public void umComponenteComNome(String nome) {
        conferirDadosContaDestinoScreen.validateName(nome);
    }

    @E("conta Orbi  e Agencia  sera exibido {string}")
    public void contaOrbiEAgenciaSeraExibido(String dados) {
        conferirDadosContaDestinoScreen.validateContaAgencia(dados);
    }

    @Entao("ela sera direcionada para uma tela de valor desejado com o texto {string}")
    public void elaSeraDirecionadaParaUmaTelaDeValorDesejadoComOTexto(String text) {
        inserirValorTransferenciaScreen.validateTitleValueTransaction(text);
    }

    @E("um campo para preencher o valor formatado para moeda")
    public void umCampoParaPreencherOValorFormatadoParaMoeda() {
        inserirValorTransferenciaScreen.validateValueVisible();
    }

    @E("inserir um valor de transferencia igual a {string}")
    public void inserirUmValorDeTransferenciaIgualA(String value) {
        this.valueTransf = inserirValorTransferenciaScreen.inputValue(value);
    }

    @Entao("sera direcionada para uma tela de {string} dos dados de transferencia")
    public void seraDirecionadaParaUmaTelaDeDosDadosDeTransferencia(String text) {
        conferirDadosTransferenciaScreen.validateTitleTransaction(text);
    }

    @E("um componente com a informacao do destinatario {string}")
    public void umComponenteComAInformacaoDoDestinatario(String destinatario) {
        conferirDadosTransferenciaScreen.validateName(destinatario);
    }

    @E("componente com o valor {string} da tranferencia")
    public void componenteComOValorDaTranferencia(String valor) {
        conferirDadosTransferenciaScreen.validateValueTransaction(valor);
    }

    @E("um os dados da conta {string} e agencia {string} serao exibidos")
    public void umOsDadosDaContaEAgenciaSeraoExibidos(String conta, String agencia) {
        conferirDadosTransferenciaScreen.validateAccount(conta);
        conferirDadosTransferenciaScreen.validateAgencia(agencia);
    }

    @E("o botao Confirmar da tela de transferencia fica habilitado")
    public void oBotaoConfirmarDaTelaDeTransferenciaFicaHabilitado() {
        conferirDadosTransferenciaScreen.validateDescBtn(BTN_CONFIRMAR);
        conferirDadosTransferenciaScreen.btnConfirmarIsEnable();
    }

    @Quando("clicar no botao em Confirmar da tela de tranferencia")
    public void clicarNoBotaoEmConfirmarDaTelaDeTranferencia() {
        conferirDadosTransferenciaScreen.validateDescBtn(BTN_CONFIRMAR);
        conferirDadosTransferenciaScreen.clickOnConfirmar();
    }

    @Entao("exibira uma animacao enquanto aguarda com a informacao {string} {string}")
    public void exibiraUmaAnimacaoEnquantoAguardaComAInformacao(String text, String compl) {
        conferirDadosTransferenciaScreen.validateLoading(text, compl);
    }

    @Entao("sera direcionada para uma tela {string} dos dados de transferencia realizada")
    public void seraDirecionadaParaUmaTelaDosDadosDeTransferenciaRealizada(String title) {
        transferenciaRealizadaScreen.validateTitleTransferenciaRealizada(title);
    }

    @E("sera apresentada a informacao {string}")
    public void seraApresentadaAInformacao(String text) {
        transferenciaRealizadaScreen.validateInfoTransferenciaRealizada(text);
    }

    @E("o botao Ver Comprovante esta habilitado")
    public void oBotaoVerComprovanteEstaHabilitado() {
        conferirDadosTransferenciaScreen.validateDescBtn(BTN_VER_COMPROVANTE);
        transferenciaRealizadaScreen.btnVerComprovanteIsEnable();
    }

    @E("o botao Fazer nova transferencia esta habilitado")
    public void oBotaoFazerNovaTransferenciaEstaHabilitado() {
        transferenciaRealizadaScreen.btnFazerNovaTransferenciaIsEnable();
    }

    @Quando("clicar no botao Fazer nova transferencia")
    public void clicarNoBotaoFazerNovaTransferencia() {
        transferenciaRealizadaScreen.clickOnFazerNovaTransferencia();
    }

    @Quando("clica no botao fechar transferencia")
    public void clicaNoBotaoFecharTransferencia() {
        transferenciaRealizadaScreen.clickFecharTransferencia();
    }

    @E("a ultima transacao no valor de {string}")
    public void aUltimaTransacaoNoValorDe(String transferenciaValue) {
        contaOrbiScreen.validateValueTransaction(transferenciaValue);
    }

    @E("apresenta a data de hoje com a descricao {string}")
    public void apresentaADataDeHojeComADescricao(String hoje) {
        contaOrbiScreen.validateDate(hoje);
    }

    @E("a descricao {string}")
    public void aDescricao(String transferencia) {
        contaOrbiScreen.validateLbTransaction(transferencia);
    }

    @Dado("clico no olho para obter o saldo do usuario na Conta")
    public void clicoNoOlhoParaObterOSaldoDoUsuarioNaConta() {
        this.balance = contaOrbiScreen.getBalanceValue();
    }

    @E("clico no olho para validar se o saldo da conta e igual ao saldo na tela de trasferencia")
    public void clicoNoOlhoParaValidarSeOSaldoDaContaEIgualAoSaldoNaTelaDeTrasferencia() {
        inserirValorTransferenciaScreen.validateBalance(balance);
    }

    @E("valido se o saldo da conta foi atualizado somando o valor da transferencia")
    public void validoSeOSaldoDaContaFoiAtualizadoSomandoOValorDaTransferencia() {
        contaOrbiScreen.validateBalanceAddTransaction(balance, valueTransf);
    }

    @E("valido se o saldo da conta foi atualizado diminuindo o valor da transferencia")
    public void validoSeOSaldoDaContaFoiAtualizadoDiminuindoOValorDaTransferencia() {
        contaOrbiScreen.validateBalanceLessTransaction(balance, valueTransf);
    }

    @E("clico no olho para validar se o saldo da conta foi carregado em tela")
    public void clicoNoOlhoParaValidarSeOSaldoDaContaFoiCarregadoEmTela() {
        inserirValorTransferenciaScreen.verifyBalanceIsVisible();
    }
}
