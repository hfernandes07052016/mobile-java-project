# language: pt

@hangout @FaqCashback
Funcionalidade: [ASSISTENTE_VIRTUAL] FAQ dos Produtos Ofertados
  Como: Vinicius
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
  Cenario: [Hangout] - Fluxo da FAQ sobre "O que e cashback"
    Quando envio a mensagem "Como funciona o cashback?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CASHBACK_ABOUT"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Onde vejo o meu saldo de cashback"
    Quando envio a mensagem "Onde vejo o meu saldo de cashback?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CASHBACK_SEE_BALANCE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Não recebi meu cashback!"
    Quando envio a mensagem "Não recebi meu cashback!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CASHBACK_NOT_RECEIVED"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "O cashback não foi registrado"
    Quando envio a mensagem "O cashback não foi registrado!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CASHBACK_NOT_REGISTERED"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Quais lojas parceiras"
    Quando envio a mensagem "Quais lojas parceiras?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CASHBACK_PARTNER_STORES"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Ganhar cashback usando meu cartão"
    Quando envio a mensagem "Eu ganho cashback usando o meu cartão?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CACHBACK_WIN"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat
    
  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Duvidas tag veloe"
    Quando envio a mensagem "Dúvidas Tag Veloe?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_CASHBACK_TAG_VELOE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat