# language: pt

@hangout
Funcionalidade: [ASSISTENTE_VIRTUAL] Consultar tela de Ajuda do Orbi
  Como: Edson
  Quero: abrir o chat para atendimento
  Para: tirar minhas dúvidas sobre o Orbi

  Contexto: Logar - Acesso o Orbi com um usuario ativo e entrar na FAQ para tirar duvidas
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que me autentico no app Orbi utilizando o usuario "63912281165"
    E insiro a senha "751359" e clico em logar
    Quando clico no botao Ajuda na Home
    E clico no botao Abrir assistente virtual na Ajuda
    E envio a mensagem "Tirar uma duvida"

  @and02 @integrationandroid @smokeandroid @smokeios
    Cenario: [Hangout] - Iniciar o fluxo de ajuda do Assistente Virtual
      Entao verifico as respostas do cliente "Edson" com "MESSAGE_HELP"
      Quando envio a mensagem "Como uso o cartão virtual?"
      Entao verifico as respostas do cliente "GLESE" com "MESSAGE_HELP_RETURN"
      Quando envio a mensagem "Sim, era isso!"
      Entao verifico as respostas do cliente "GLESE" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
      Quando envio a mensagem "Não, era só isso."
      Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Mostrar opcoes do menu de ajuda
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_HELP"
    Quando envio a mensagem "Input inesperado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_HELP_BACK_MENU"
    Quando envio a mensagem "Voltar para o menu"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_HELP"
    Quando envio a mensagem "SAIR"
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Input inesperado - Fluxo nao entendi
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_HELP"
    Quando envio a mensagem "Meu time vai ser campeão?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_HELP_BACK_MENU_CALL"
    Quando envio a mensagem "Quero voltar para o menu"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_HELP"
    Quando envio a mensagem "SAIR"
    Entao valido o encerramento do chat
