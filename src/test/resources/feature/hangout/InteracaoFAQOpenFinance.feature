# language: pt

@hangout
Funcionalidade: [ASSISTENTE_VIRTUAL] FAQ dos Produtos Ofertados - Pix varejo
  Como: Vinicius
  Quero: Acessar a FAQ dos produtos ofertados
  Para: tirar minhas duvidas sobre os produtos do pix

  Contexto: Logar - Acesso o Orbi com um usuario ativo e entrar na FAQ para tirar duvidas
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que me autentico no app Orbi utilizando o usuario "68578747003"
    E insiro a senha "010203" e clico em logar
    Quando clico no botao Ajuda na Home
    E clico no botao Abrir assistente virtual na Ajuda
    E envio a mensagem "Tirar uma duvida"

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "O que e Open Finance"
    Quando envio a mensagem "O que é Open Finance?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_ASK_ABOUT"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Open Finance e seguro"
    Quando envio a mensagem "Open Finance é seguro?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_IS_SAFE"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Controle dos dados esta na mao do cliente"
    Quando envio a mensagem "Controle dos dados está na mão do cliente."
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_DATA_CONTROL"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Como o outro banco recebera as minhas informacoes"
    Quando envio a mensagem "Como o outro banco receberá as minhas informações?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_INFORMATION_FOR_OTHER_BANK"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Quais as vantagens do Open Finance"
    Quando envio a mensagem "Quais as vantagens do Open Finance?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_BENEFITS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Quais dados posso compartilhar com o Open Finance"
    Quando envio a mensagem "Quais dados posso compartilhar com o Open Finance?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_DATA_SHARE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Autorizar o compartilhamento dos meus dados no Open Finance"
    Quando envio a mensagem "Quais são as orientações para autorizar o compartilhamento dos meus dados no Open Finance?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_AUTH_DATA_SHARE"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Compartilhar os dados do Orbi Bank com outra instituicao"
    Quando envio a mensagem "Como compartilhar os dados do Orbi Bank com outra instituição?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_AUTH_DATA_SHARE_TO_OTHER_BANK"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Compartilhar os dados de outra instituição financeira com o Orbi Bank"
    Quando envio a mensagem "Como compartilhar os dados de outra instituição financeira com o Orbi Bank?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_AUTH_DATA_SHARE_TO_ORBI"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Qual e a diferenca entre Pix e Open Finance"
    Quando envio a mensagem "Qual é a diferença entre Pix e Open Finance?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_PIX_DIFFERENCE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "O Pix faz parte do Open Finance"
    Quando envio a mensagem "O Pix faz parte do Open Finance?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_PIX_IS_PART"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Open Finance se nao uso o App ou Internet Banking"
    Quando envio a mensagem "Posso usar o Open Finance se não uso o App ou Internet Banking?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_WITHOUT_APP_OR_INTERNET_BANKING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "O Open Finance tem algum custo pra mim"
    Quando envio a mensagem "O Open Finance tem algum custo pra mim?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_HAS_COST"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Quais os canais de ajuda"
    Quando envio a mensagem "Preciso de mais informações. Quais os canais de ajuda?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_OPEN_FINANCE_JELP_CHANNELS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat