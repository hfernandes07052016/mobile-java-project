# language: pt

@hangout
Funcionalidade: [ASSISTENTE_VIRTUAL] FAQ dos Produtos Ofertados
  Como: Usuario
  Quero: Ofender o chat
  Para: Verificar o tratamento de ofensas

  Contexto: Logar - Acesso o Orbi com um usuario ativo e entrar na FAQ para tirar duvidas
    Dado que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    Quando a cliente insere o CPF
    E insiro a senha "687017" e clico em logar
    Quando clico no botao Ajuda na Home
    E clico no botao Abrir assistente virtual na Ajuda


  @and02 @integrationandroid
  Cenario: [Hangout] - Ofensas ao chat - Fluxo para ofensas machistas misoginia homofobicas ou racistas
    Quando envio a mensagem "Nao gosto de Gay seu negro"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OFFENSE_RACIST_TREATMENT"
    E valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Ofensas ao chat - Fluxo para ofensas simples
    Quando envio a mensagem "Vai se ferrar"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OFFENSE_WRONG_TREATMENT"
    E verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OFFENSE_OTHER_FLOW"
    Quando envio a mensagem "Eu nao ligo vai se ferrar"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OFFENSE_WRONG_TREATMENT"
    E verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OFFENSE_OTHER_FLOW"
    Quando envio a mensagem "Eu nao ligo vai se ferrar"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OFFENSE_WRONG_TREATMENT_FINISH"
    E valido o encerramento do chat
    