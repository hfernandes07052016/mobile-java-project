#language: pt

@account @accountReceiptsQuickDraw
Funcionalidade: [ACCOUNT] - Visualizar Comprovante de Saque Rapido Atraves do Extrato de Movimentacoes
  Como: usuario do app Orbi
  Quero: ter como visualizar o comprovante de uma transacao saque rapido efetuada na conta de pagamento,
  clicando diretamento no lancamento no extrato e em momento posterior a transacao.
  Para: conferir as as minhas movimentacoes e emitir um comprovante de pagamento em tela.

  Contexto: Logar - Acesso o Orbi com um usuario valido e acesso menu Conta
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "username_account_quick_draw" e senha "password_account" e estou na tela Conta

  @and01 @ios02 @smokeandroid @smokeios
  Cenario: [Account] – Visualizar Comprovante de Saque Rapido atraves da Home da Conta
    Quando clico no recibo de comprovante na home da conta
    Entao verifico que estou na tela "Comprovante" de Transacoes
    E valido que o comprovante tenha os seguintes dados da transacao: "VALOR", "DATA DO PAGAMENTO", "DESCRIÇÃO"
    E valido que o comprovante tenha os dados do destinatario: "RECEBEDOR"

  @and02 @ios02 @integrationandroid @integrationios
  Cenario: [Account] – Visualizar Comprovante de Saque Rapido atraves do Filtro de Movimentacoes
    Quando clico no atalho do carrossel "Movimentações" na tela "Conta"
    E valido que estou na tela "Movimentações"
    E clico no botao de filtrar movimentacoes
    E seleciono opcao de periodo personalizada
    E clico para informar a data de inicio
    E seleciono a data "01/06/2023"
    E clico para informar a data de fim
    E seleciono a data "26/06/2023"
    E aplico o filtro selecionado
    Quando clico no recibo de comprovante na tela de Movimentacoes
    Entao verifico que estou na tela "Comprovante" de Transacoes
    E valido que o comprovante tenha os seguintes dados da transacao: "VALOR", "DATA DO PAGAMENTO", "DESCRIÇÃO"
    E valido que o comprovante tenha os dados do destinatario: "RECEBEDOR"

  @and01 @ios02 @smokeandroid @smokeios
  Cenario: [Account] – Compartilhar Comprovante de Saque Rapido atraves da Home da Conta
    Quando clico no recibo de comprovante na home da conta
    Entao verifico que estou na tela "Comprovante" de Transacoes
    E valido que e possivel clicar no botao Compartilhar na tela Comprovante de Transacoes