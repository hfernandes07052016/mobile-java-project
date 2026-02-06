#language: pt

@account @accountCancel
Funcionalidade: [ACCOUNT] - Encerrar Conta o app Orbi
  Como: Renata
  Quero: solicitar o encerramento da minha conta de pagamento no Orbi.
  Para: encerrar a conta, uma vez que não tenho mais interesse em operar com esta conta.

  Contexto: Logar - Acesso a tela de boas vindas do app Orbi
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas

  @and02 @ios05 @smokeandroid @smokeios
  Cenario: [Account] – Validar a tela de Solicitacao de cancelamento
    Dado que estou logado no app Orbi com usuario "username_account_without_transactions" e senha "password_account" e estou na tela Conta
    E clico no atalho do carrossel "Minha conta" na tela "Conta"
    E valido que estou na tela "Minha conta"
    Quando clico na opcao "Encerrar conta" na lista da tela Minha Conta
    Entao e exibida a opcao quero encerrar minha conta
    E valido se contem o trecho "ACCOUNT_CLOSURE_SCREEN_GOOD_BYE_MESSAGE"
    E valido se contem o trecho "ACCOUNT_CLOSURE_SCREEN_CONFIRMATION_MESSAGE"

  @and02 @ios03 @smokeandroid @smokeios
  Cenario: [Account] – Apresenta pendencia e nao permite avancar no cancelamento quando cliente possui saldo
    Dado que estou logado no app Orbi com usuario "username_account_balance" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    Entao sera redirecionado para a tela Encerrar Conta Pendencias
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BALANCE"
    E valido se contem o trecho "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_TRANSFER_BALANCE"
    E o botao Encerrar Conta esta desabilitado na tela de pendencias

  @and02 @ios01 @integrationandroid @integrationios
  Cenario: [Account] – Apresenta pendencia e nao permite avancar no cancelamento quando cliente possui chave pix
    Dado que estou logado no app Orbi com usuario "username_account_pix_key" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    Entao sera redirecionado para a tela Encerrar Conta Pendencias
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES" no fluxo de encerramento
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS"
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS_DESCRIPTION"
    E o botao Encerrar Conta esta desabilitado na tela de pendencias

  @and02 @ios02 @integrationandroid @integrationios
  Cenario: [Account] – Apresenta pendencia e nao permite avancar no cancelamento quando cliente possui saldo e chave pix
    Dado que estou logado no app Orbi com usuario "username_account_balance_pix_key" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    Entao sera redirecionado para a tela Encerrar Conta Pendencias
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES" no fluxo de encerramento
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BALANCE"
    E valido se contem o trecho "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_TRANSFER_BALANCE"
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS"
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS_DESCRIPTION"
    E o botao Encerrar Conta esta desabilitado na tela de pendencias

  @and02 @ios01 @integrationandroid @integrationios
  Cenario: [Account] – Validar a lista de motivos de cancelamento
    Dado que estou logado no app Orbi com usuario "username_account_without_transactions" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    Entao sera redirecionado para a tela Qual o motivo do cancelamento
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_INFORM_THE_REASON"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_I_ALREADY_HAVE"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_DID_NOT_MEET_NEEDS"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_ACCOUNT_VERY_CONFUSING"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_OPENED_ACCOUNT_BY_ACCIDENT"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_ANOTHER_MOTIVE"
    E o botao "Continuar" da tela esta desabilitado

  @and02 @ios03 @integrationandroid @integrationios
  Cenario: [Account] – Ao selecionar um motivo de cancelamento igual a "outro" e informar o campo Motivo habilita o botao Continuar
    Dado que estou logado no app Orbi com usuario "username_account_without_transactions" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    E clico no botao Quero encerrar minha conta
    Entao sera redirecionado para a tela Qual o motivo do cancelamento
    Quando seleciono outro motivo
    E informo a descricao do motivo "Motivo para cancelamento informado"
    Entao o botao "Continuar" da tela esta habilitado

  @and02 @ios01 @integrationandroid @integrationios
  Cenario: [Account] – Validar o aceite dos termos de cancelamento
    Dado que estou logado no app Orbi com usuario "username_account_without_transactions" e senha "password_account" e estou na tela Conta
    E estou na tela de Termos de cancelamento da conta
    Quando clico em aceitar os termos de cancelamento
    Entao o botao "Continuar" da tela esta habilitado

  @and02 @ios02 @integrationandroid @integrationios @bs489370
  Cenario: [Account] – Apresenta pendencia e nao permite avancar quando cliente possui bloqueio judicial
    Dado que estou logado no app Orbi com usuario "username_account_blocked_funds" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    Entao sera redirecionado para a tela Encerrar Conta Pendencias
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES" no fluxo de encerramento
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BLOCKED_FUNDS"
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BLOCKED_FUNDS_DESCRIPTION"
    E o botao Encerrar Conta esta desabilitado na tela de pendencias

  @and02 @ios02 @integrationandroid @integrationios @bs489370
  Esquema do Cenario: [Account] – Apresenta pendencia e nao permite avancar quando cliente possui valores bloqueados - <cenario>
    Dado que estou logado no app Orbi com usuario "<username>" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    Entao sera redirecionado para a tela Encerrar Conta Pendencias
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BLOCKED_FUNDS" no fluxo de encerramento
    E valido a mensagem "<mensagem1>"
    E valido a mensagem "<mensagem2>"
    E o botao Encerrar Conta esta desabilitado na tela de pendencias
    Exemplos:
      | cenario                 | username                                 | mensagem1                                 | mensagem2                                  |
      | bloqueio e saldo        | username_account_balance_blocked         | ACCOUNT_CLOSURE_SCREEN_PENDENCIES         | ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BALANCE  |
      | bloqueio e chave        | username_account_blocked_pix_key         | ACCOUNT_CLOSURE_SCREEN_PENDENCIES         | ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS |
      | bloqueio, saldo e chave | username_account_balance_blocked_pix_key | ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BALANCE | ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS |