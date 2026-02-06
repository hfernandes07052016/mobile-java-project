# language: pt

@hangout
Funcionalidade: [ASSISTENTE_VIRTUAL] Exibir video de boas vindas
  Como: GLEYDIANA
  Quero: Que me mostre o video das funcionalidades
  Para: Saber das funcionalidades

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    Quando a cliente insere o CPF
    E insiro a senha "687017" e clico em logar
    Quando clico no botao Ajuda na Home
    Quando clico no botao Abrir assistente virtual na Ajuda

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo para exibir os cards de deposito e pix
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_WELLCOME"
    Quando envio a mensagem "Agora não."
    Entao verifico as respostas do cliente "GLEYDIANA" com "MESSAGE_FAQ_ACCOUNT_FEATURES_VIDEO_NO"
    Quando envio a mensagem "Finalizar atendimento"
    Entao valido o encerramento do chat
    Quando envio a mensagem "Ola Assistente virtual!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_EVALUATION_MENU"
    Entao valido o card de deposito
    Quando envio a mensagem "Finalizar atendimento"
    Entao valido o encerramento do chat
    Quando envio a mensagem "Ola Assistente virtual!"
    Entao verifico as respostas do cliente "GLEYDIANA" com "MESSAGE_WELLCOME"
    Quando envio a mensagem "Finalizar atendimento"
    Entao valido o encerramento do chat
    Quando envio a mensagem "Ola Assistente virtual!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_WELLCOME"
    Entao valido o card de cadastro chave Pix
    Quando envio a mensagem "Finalizar atendimento"
    Entao valido o encerramento do chat