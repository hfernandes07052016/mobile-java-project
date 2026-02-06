# language: pt

@hangout
Funcionalidade: [ASSISTENTE_VIRTUAL] FAQ dos Produtos Ofertados
  Como: Edson
  Quero: Acessar a FAQ dos produtos ofertados
  Para: tirar minhas duvidas sobre os produtos

  Contexto: Logar - Acesso o Orbi com um usuario ativo e entrar na FAQ para tirar duvidas
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que me autentico no app Orbi utilizando o usuario "68578747003"
    E insiro a senha "010203" e clico em logar
    Quando clico no botao Ajuda na Home
    E clico no botao Abrir assistente virtual na Ajuda
    E envio a mensagem "Tirar uma duvida"

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - O que e a Orbi Bank
    Quando envio a mensagem "O que e a Orbi Bank"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_WHAT_IS_ORBIBANK"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - A minha conta Orbi tera cartao de débito
    Quando envio a mensagem "A minha conta Orbi tera cartao de debito?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HAS_CARD"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Ativacao de cartao virtual
    Quando envio a mensagem "Como ativar o cartão virtual do Meu Cartão no app do Orbi Bank?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ACTIVATE_CARD"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Compras com o OrbiBank
    Quando envio a mensagem "Como faço compras com o Orbi Bank (cartão)?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_BUY_WITH_ORBIBANK"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

#  @and02 @integrationandroid @pbi423657
#  Cenario: [Hangout] - Fluxo da FAQ sobre - Como utilizar o cartao virtual da conta digital para compras
#    Quando envio a mensagem "Como utilizar o cartão virtual da conta digital para compras?"
#    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_UTTER_HOR_TO_USE_TO_BUY"
#    Quando envio a mensagem "Não, obrigado"
#    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
#    Quando envio a mensagem "Sim, era isso!"
#    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
#    Quando envio a mensagem "Não, era só isso."
#    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Posso solicitar aumento de limite do cartao de credito Orbi
    Quando envio a mensagem "Posso solicitar aumento de limite do cartão de crédito Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_LIMIT_UPGRADE"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como solicito o aumento de limite do Meu Cartao
    Quando envio a mensagem "Como solicito o aumento de limite do Meu Cartão?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_LIMIT_HOW_UPGRADE"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - O que e cartao virtual
    Quando envio a mensagem "O que é cartão virtual?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ASK_ABOUT_GENERAL"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como visualizo o cartao virtual orbi
    Quando envio a mensagem "Como visualizo o cartão virtual orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_VIRTUAL_CARD_INFOS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Qual o numero do meu cartao virtual
    Quando envio a mensagem "Qual o número do meu cartão virtual?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_VIRTUAL_CARD_INFOS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como utilizo o cartao virtual orbi
    Quando envio a mensagem "Como utilizo o cartão virtual orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_VIRTUAL_CARD_INFOS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Onde vao aparecer os gastos que realizar com o cartao virtual
    Quando envio a mensagem "Onde vão aparecer os gastos que realizar com o cartão virtual?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CHOICE_BANK/MYCARD"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - E possivel acessar historico de faturas
    Quando envio a mensagem "É possível acessar histórico de faturas?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_FINANCIAL_MOVEMENTS_HISTORIC"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Posso sacar dinheiro da minha conta Orbi
    Quando envio a mensagem "Posso sacar dinheiro da minha conta Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_WITHDRAW"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Se eu nao quiser mais utilizar o cartao virtual posso bloquear
    Quando envio a mensagem "Se eu não quiser mais utilizar o cartão virtual posso bloquear?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_BLOCK_CARD_CHOICE"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como realizar a atualizacao do meu cadastro
    Quando envio a mensagem "Como realizar a atualização do meu cadastro?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_UPDATE_CLIENT_INFORMATION"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como eu faco para pagar contas com a minha conta Orbi
    Quando envio a mensagem "Como eu faço para pagar contas com a minha conta Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PAY_BILLS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - E possivel parcelar a fatura pelo APP
    Quando envio a mensagem "É possível parcelar a fatura pelo APP?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_INVOICE_PAYMENT"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Posso pagar a fatura do MC utilizando o saldo da minha conta Orbi
    Quando envio a mensagem "Posso pagar a fatura do MC utilizando o saldo da minha conta Orbi?"
    Entao verifico as respostas do cliente "Edson" com "ESSAGE_FAQ_ORBI_INVOICE_PAYMENT_PAY"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Quais funcionalidades do MC estao disponiveis no app Orbi
    Quando envio a mensagem "Quais funcionalidades do MC estão disponíveis no app Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_FEATURES"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como alterar o vencimento da fatura do Meu Cartao
    Quando envio a mensagem "Quais funcionalidades do MC estão disponíveis no app Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_FEATURES"
    Quando envio a mensagem "Como alterar o vencimento da fatura do Meu Cartão?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_FEATURES_CHANGE_EXPIRATION"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como utilizar o Meu Cartao no exterior
    Quando envio a mensagem "Quais funcionalidades do MC estão disponíveis no app Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_FEATURES"
    Quando envio a mensagem "Como utilizar o Meu Cartão no exterior?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_FEATURES_USE_ABROAD"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como faco para habilitar o cartao virtual da conta digital
    Quando envio a mensagem "Como faço para habilitar o cartão virtual da conta digital?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ENABLE_CARD"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Sera possivel solicitar o cartao fisico pelo APP
    Quando envio a mensagem "Será possível solicitar o cartão físico pelo APP?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_REQUEST_PHYSICALCARD_THROUGH_APP"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Consigo alterar a data de vencimento da fatura pelo APP
    Quando envio a mensagem "Consigo alterar a data de vencimento da fatura pelo APP?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CHANGE_EXPIRATION_THROUGH_APP"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Se estiver em atraso com a fatura do MC a minha conta Orbi sera bloqueada
    Quando envio a mensagem "Se estiver em atraso com a fatura do MC, a minha conta Orbi será bloqueada?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_BLOCK_CARD"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Posso excluir o meu cartao virtual e gerar outro
    Quando envio a mensagem "Posso excluir o meu cartão virtual e gerar outro?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_DELETED_VIRTUAL"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como eu faco para colocar dinheiro na minha conta Orbi
    Quando envio a mensagem "Como eu faço para colocar dinheiro na minha conta Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_DEPOSITY"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - O que e Saque Rapido
    Quando envio a mensagem "O que e Saque Rapido?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_HOW_IS"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Contratar Saque Rapido
    Quando envio a mensagem "Como contratar o Saque Rapido?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_CONTRACTOR"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Prazos para receber os valores
    Quando envio a mensagem "Qual o prazo pra receber o valor do Saque Rapido na minha conta?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_DEADLINE_RECEIVE"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Valores de taxas do Saque Rapido
    Quando envio a mensagem "Qual a taxa da operacao?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_RATE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Prazo para parcelamento do Saque Rapido
    Quando envio a mensagem "Qual o parcelamento maximo do Saque Rapido?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_INSTALLMENT"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Pagar parcelas do Saque Rapido
    Quando envio a mensagem "Como faco para pagar as parcelas do Saque Rapido?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_PAYMENT_INSTALLMENTS"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Prazos da contratacao do saque rapido
    Quando envio a mensagem "Em quanto tempo, apos a contratacao, devo iniciar o pagamento?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_PAYMENT_TIME"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Cancelamento da contratacao do saque rapido
    Quando envio a mensagem "Posso cancelar a operacao contratada?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_CANCEL_CONTRACT"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Contratar mais de um saque rapido
    Quando envio a mensagem "Posso contratar mais de um Saque Rapido?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_MORE_0NE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Quitar o contrato do saque rapido
    Quando envio a mensagem "Como faco para quitar o meu contrato de Saque Rapido?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_ANTICIPATOR"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Interferencia dos limites da conta
    Quando envio a mensagem "O limite de Saque Rapido interfere no limite de compras do cartao?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_INTERFERE_LIMIT"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Pre aprovacao do saque rapido
    Quando envio a mensagem "O que significa limite pre aprovado de Saque Rapido?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_APROVED_LIMIT"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Aumentar limite saque rapido
    Quando envio a mensagem "Como faço para aumentar o meu limite de Saque Rapido?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_SAQUE_RAPIDO_INCREASE_LIMIT"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes desconhecidas - Meu cartao"
    Quando envio a mensagem "Não reconheço uma ou mais compras"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MEUCARTAO_UNKNOWN"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes duplicadas - Meu cartao"
    Quando envio a mensagem "Débito (compras) ou crédito duplicado na fatura"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MEUCARTAO_DUPLICATED"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat
    
  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Solicitacao - Meu cartao"
    Quando envio a mensagem "Não reconheço o cartão / “Não fiz/pedi” (MC)"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MEUCARTAO_SOLICITATION"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Estornar compra - Falar com vendedor"
    Quando envio a mensagem "Quero estornar uma compra"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MEUCARTAO_REVERSE"
    Quando envio a mensagem "Sim, busquei"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MEUCARTAO_REVERSE_SELLER"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Estornar compra - Contato com o vendedor"
    Quando envio a mensagem "Quero estornar uma compra"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MEUCARTAO_REVERSE"
    Quando envio a mensagem "Ainda nao"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MEUCARTAO_REVERSE_SEARCH"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Esquecer a senha transacional"
    Quando envio a mensagem "Esqueci a senha transacional do Meu Cartão. E agora?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MC_TRASACTIONAL_PASSWORD"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat