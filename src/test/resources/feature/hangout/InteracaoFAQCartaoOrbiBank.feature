# language: pt

@hangout
Funcionalidade: [ASSISTENTE_VIRTUAL] FAQ dos Produtos Ofertados
  Como: Edson
  Quero: Acessar a FAQ dos produtos ofertados
  Para: tirar minhas duvidas sobre os produtos / cartao do Orbi Bank

  Contexto: Logar - Acesso o Orbi com um usuario ativo e entrar na FAQ para tirar duvidas
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que me autentico no app Orbi utilizando o usuario "16561872800"
    E insiro a senha "010203" e clico em logar
    Quando clico no botao Ajuda na Home
    E clico no botao Abrir assistente virtual na Ajuda
    E envio a mensagem "Tirar uma duvida"

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - A minha conta Orbi tera cartao de debito
    Quando envio a mensagem "A minha conta Orbi tera cartao de debito?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_HAS_CARD"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Ativacao de cartao virtual
    Quando envio a mensagem "Como ativar o cartão virtual do Orbi Bank?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_ACTIVATE_CARD"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Compras com o OrbiBank
    Quando envio a mensagem "Como faço compras com o Orbi Bank (cartão)?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_BUY_WITH_ORBIBANK"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Posso solicitar aumento de limite do cartao de credito Orbi
    Quando envio a mensagem "Posso solicitar aumento de limite do cartão de crédito Orbi Bank?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_BUY_LIMIT_UPGRADE"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como solicito o aumento de limite do Meu Cartao
    Quando envio a mensagem "Como solicito o aumento de limite do cartão Orbi Bank?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_HOW_LIMIT_UPGRADE"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - O que e cartao virtual
    Quando envio a mensagem "O que é cartão virtual?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_ASK_ABOUT_GENERAL"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como visualizo o cartao virtual orbi
    Quando envio a mensagem "Como visualizo o cartão virtual orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_CARD_INFOS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Qual o numero do meu cartao virtual
    Quando envio a mensagem "Qual o número do meu cartão virtual?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_CARD_INFOS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como utilizo o cartao virtual orbi
    Quando envio a mensagem "Como utilizo o cartão virtual orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_CARD_INFOS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Onde vao aparecer os gastos que realizar com o cartao virtual
    Quando envio a mensagem "Onde vão aparecer os gastos que realizar com o cartão virtual?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_CHOICE_BANK"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - E possivel acessar historico de faturas
    Quando envio a mensagem "É possível acessar histórico de faturas?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_FINANCIAL_MOVEMENTS_HISTORIC"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Posso sacar dinheiro da minha conta Orbi
    Quando envio a mensagem "Posso sacar dinheiro da minha conta Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_WITHDRAW"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Se eu nao quiser mais utilizar o cartao virtual posso bloquear
    Quando envio a mensagem "Se eu não quiser mais utilizar o cartão virtual posso bloquear?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_BLOCK_CARD_CHOICE"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como realizar a atualizacao do meu cadastro
    Quando envio a mensagem "Como realizar a atualização do meu cadastro?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_CLIENT_INFORMATION"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como realizar a atualizacao do meu cadastro
    Quando envio a mensagem "O que é a conta Orbi Bank?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_ABOUT_ORBI_BANK"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como eu faco para pagar contas com a minha conta Orbi
    Quando envio a mensagem "Como eu faço para pagar contas com a minha conta Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_PAY_BILLS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - E possivel parcelar a fatura pelo APP
    Quando envio a mensagem "É possível parcelar a fatura pelo APP?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_INVOICE_PAYMENT"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Posso pagar a fatura do MC utilizando o saldo da minha conta Orbi
    Quando envio a mensagem "Posso pagar a fatura do MEU CARTAO utilizando o saldo da minha conta Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_INVOICE_PAYMENT_PAY"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Quais funcionalidades do MC estao disponiveis no app Orbi
    Quando envio a mensagem "Quais funcionalidades do MEU CARTAO estão disponíveis no app Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_FEATURES"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como utilizar o Meu Cartao no exterior
    Quando envio a mensagem "Como utilizar o cartão Orbi Bank no exterior?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_CARD_ABROAD_ORBI"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Sera possivel solicitar o cartao fisico pelo APP
    Quando envio a mensagem "Será possível solicitar o cartão físico pelo APP?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_PHYSICALCARD_THROUGH_APP"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Consigo alterar a data de vencimento da fatura pelo APP
    Quando envio a mensagem "Como alterar o vencimento da fatura do Meu Cartão?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_EXPIRATION_THROUGH_APP"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Se estiver em atraso com a fatura do MC a minha conta Orbi sera bloqueada
    Quando envio a mensagem "Se estiver em atraso com a fatura do MC, a minha conta Orbi será bloqueada?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_PAY_BLOCK_CARD"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Posso excluir o meu cartao virtual e gerar outro
    Quando envio a mensagem "Posso excluir o meu cartão virtual e gerar outro?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_DELETED_VIRTUAL_CARD"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre - Como eu faco para colocar dinheiro na minha conta Orbi
    Quando envio a mensagem "Como eu faço para colocar dinheiro na minha conta Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_DEPOSITY"
    Quando envio a mensagem "Não, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Esquecer a senha transacional"
    Quando envio a mensagem "Esqueci a senha transacional. E agora?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_TRASACTIONAL_PASSWORD"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Esquecer a senha transacional"
    Quando envio a mensagem "Como emitir o informe de rendimentos da minha conta Orbi Bank?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CARTAOORBIBANK_PHYSICALCARD_THROUGH_APP"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat