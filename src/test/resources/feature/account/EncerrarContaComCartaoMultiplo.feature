#language: pt

@account @accountCancelWithMultipleCard
Funcionalidade: [ACCOUNT] - Encerrar Conta o app Orbi com Cartao Multiplo
  Como: Renata
  Quero: solicitar o encerramento da minha conta de pagamento no Orbi.
  Para: encerrar a conta, uma vez que não tenho mais interesse em operar com esta conta.

  Contexto: Logar - Acesso a tela de boas vindas do app Orbi
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas

  @and02 @ios05 @smokeandroid @smokeios
  Cenario: [Account] – Validar a tela de Solicitacao de cancelamento com cartao multiplo
    Dado que estou logado no app Orbi com usuario "username_account_without_transactions_multiple" e senha "password_account" e estou na tela Conta
    E clico no atalho do carrossel "Minha conta" na tela "Conta"
    E valido que estou na tela "Minha conta"
    Quando clico na opcao "Encerrar conta" na lista da tela Minha Conta
    Entao e exibida a opcao quero encerrar minha conta
    E valido se contem o trecho "ACCOUNT_CLOSURE_SCREEN_GOOD_BYE_MESSAGE"
    E valido se contem o trecho "ACCOUNT_CLOSURE_SCREEN_CONFIRMATION_MESSAGE_MULTIPLE"

  @and02 @ios03 @smokeandroid @smokeios
  Cenario: [Account] – Apresenta pendencia e nao permite avancar no cancelamento da conta com cartao multiplo, quando cliente possui saldo
    Dado que estou logado no app Orbi com usuario "username_account_balance_multiple" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    E estou na tela de aviso de cancelamento do cartao
    E clico no botao de Continuar na tela de Aviso Cancelamento do Cartao
    Entao sera redirecionado para a tela Encerrar Conta Pendencias
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BALANCE"
    E valido se contem o trecho "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_TRANSFER_BALANCE"
    E o botao Encerrar Conta esta desabilitado na tela de pendencias

  @and02 @ios01 @integrationandroid @integrationios
  Cenario: [Account] – Apresenta pendencia e nao permite avancar no cancelamento da conta com cartao multiplo, quando cliente possui chave pix
    Dado que estou logado no app Orbi com usuario "username_account_pix_key_multiple" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    E estou na tela de aviso de cancelamento do cartao
    E clico no botao de Continuar na tela de Aviso Cancelamento do Cartao
    Entao sera redirecionado para a tela Encerrar Conta Pendencias
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES" no fluxo de encerramento
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS"
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS_DESCRIPTION"
    E o botao Encerrar Conta esta desabilitado na tela de pendencias

  @and02 @ios02 @integrationandroid @integrationios
  Cenario: [Account] – Apresenta pendencia e nao permite avancar no cancelamento da conta com cartao multiplo, quando cliente possui saldo e chave pix
    Dado que estou logado no app Orbi com usuario "username_account_balance_pix_key_multiple" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    E estou na tela de aviso de cancelamento do cartao
    E clico no botao de Continuar na tela de Aviso Cancelamento do Cartao
    Entao sera redirecionado para a tela Encerrar Conta Pendencias
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES" no fluxo de encerramento
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BALANCE"
    E valido se contem o trecho "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_TRANSFER_BALANCE"
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS"
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS_DESCRIPTION"
    E o botao Encerrar Conta esta desabilitado na tela de pendencias

  @and02 @ios01 @integrationandroid @integrationios
  Cenario: [Account] – Validar a lista de motivos de cancelamento da conta com cartao multiplo
    Dado que estou logado no app Orbi com usuario "username_account_without_transactions_multiple" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    E estou na tela de aviso de cancelamento do cartao
    E clico no botao de Continuar na tela de Aviso Cancelamento do Cartao
    Entao sera redirecionado para a tela Qual o motivo do cancelamento
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_INFORM_THE_REASON"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_I_ALREADY_HAVE"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_DID_NOT_MEET_NEEDS"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_ACCOUNT_VERY_CONFUSING"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_OPENED_ACCOUNT_BY_ACCIDENT"
    E valido a mensagem "ACCOUNT_CLOSURE_REASON_ANOTHER_MOTIVE"
    E o botao "Continuar" da tela esta desabilitado

  @and02 @ios03 @integrationandroid @integrationios
  Cenario: [Account] – Ao selecionar um motivo de cancelamento da conta com cartao multiplo, igual a "outro" e informar o campo Motivo habilita o botao Continuar
    Dado que estou logado no app Orbi com usuario "username_account_without_transactions_multiple" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    E clico no botao Quero encerrar minha conta
    E estou na tela de aviso de cancelamento do cartao
    E clico no botao de Continuar na tela de Aviso Cancelamento do Cartao
    Entao sera redirecionado para a tela Qual o motivo do cancelamento
    Quando seleciono outro motivo
    E informo a descricao do motivo "Motivo para cancelamento informado"
    Entao o botao "Continuar" da tela esta habilitado

  @and02 @ios01 @integrationandroid @integrationios
  Cenario: [Account] – Validar o aceite dos termos de cancelamento da conta com cartao multiplo
    Dado que estou logado no app Orbi com usuario "username_account_without_transactions_multiple" e senha "password_account" e estou na tela Conta
    E estou na tela de Termos de cancelamento da conta com cartao multiplo
    Quando clico em aceitar os termos de cancelamento
    Entao o botao "Continuar" da tela esta habilitado

  @and02 @ios02 @integrationandroid @integrationios @bs489370
  Esquema do Cenario: [Account] – Apresenta pendencias no cancelamento de conta com cartao multiplo e com valores bloqueados - <cenario>
    Dado que estou logado no app Orbi com usuario "<username>" e senha "password_account" e estou na tela Conta
    E estou na tela Encerrar conta
    Quando clico no botao Quero encerrar minha conta
    E estou na tela de aviso de cancelamento do cartao
    E clico no botao de Continuar na tela de Aviso Cancelamento do Cartao
    Entao sera redirecionado para a tela Encerrar Conta Pendencias
    E valido a mensagem "ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BLOCKED_FUNDS" no fluxo de encerramento
    E valido a mensagem "<mensagem1>"
    E valido a mensagem "<mensagem2>"
    E o botao Encerrar Conta esta desabilitado na tela de pendencias
    Exemplos:
      | cenario                 | username                                      | mensagem1                                 | mensagem2                                  |
      | bloqueio e saldo        | user_account_balance_blocked_multiple         | ACCOUNT_CLOSURE_SCREEN_PENDENCIES         | ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BALANCE  |
      | bloqueio e chave        | user_account_blocked_pix_key_multiple         | ACCOUNT_CLOSURE_SCREEN_PENDENCIES         | ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS |
      | bloqueio, saldo e chave | user_account_balance_blocked_pix_key_multiple | ACCOUNT_CLOSURE_SCREEN_PENDENCIES_BALANCE | ACCOUNT_CLOSURE_SCREEN_PENDENCIES_PIX_KEYS |