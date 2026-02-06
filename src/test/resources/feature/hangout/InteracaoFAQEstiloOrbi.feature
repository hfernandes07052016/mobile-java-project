# language: pt

@hangout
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
  Cenario: [Hangout] - Fluxo da FAQ sobre "O que é Estilo Orbi"
    Quando envio a mensagem "O que é Estilo Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_ORBI_ASK_ABOUT"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Cadastrar no programa"
    Quando envio a mensagem "Como eu me cadastro no programa?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_ORBI_REGISTER"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Pagamento para participar do programa"
    Quando envio a mensagem "Eu tenho que pagar para participar do programa?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_ORBI_NEED_PAYMENT"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Pagamento para participar do programa"
    Quando envio a mensagem "Eu tenho que pagar para participar do programa?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_ORBI_NEED_PAYMENT"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Registro de pontos"
    Quando envio a mensagem "Fiz uma compra em outra loja e os pontos não foram registrados."
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_ORBI_UNREGISTRED_POINTS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Marcas participantes do programa"
    Quando envio a mensagem "Quais são as marcas participantes do programa?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_ORBI_PARTNERS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Pontos do estilo Orbi"
    Quando envio a mensagem "O que são os pontos do Estilo Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_POINTS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Categorias do estilo orbi"
    Quando envio a mensagem "Quais são as categorias do Estilo Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_CATEGORIES"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Acumular pontos"
    Quando envio a mensagem "Como faço para acumular pontos?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_ACCUMULATE_POINTS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Expirar pontos"
    Quando envio a mensagem "Os pontos têm validade de expirar?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_POINTS_VALIDITY"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Transferir pontos"
    Quando envio a mensagem "Os pontos são transferíveis?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_TRANSFERABLE_POINTS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Finalidade dos pontos"
    Quando envio a mensagem "Eu posso usar meus pontos para outra finalidade?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_EXCHANGE_POINTS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Expirar pontos"
    Quando envio a mensagem "É possível recuperar meus pontos depois de expirar?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_EXPIRED_POINTS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Mudança de categoria"
    Quando envio a mensagem "Como funciona a mudança de categoria?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_CHANGE_CATEGORY"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Nivel de categoria do Estilo"
    Quando envio a mensagem "Como sei qual meu nível no Estilo Orbi?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_MY_CATEGORY"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Beneficios cliente conecta"
    Quando envio a mensagem "Eu sou cliente conecta, quais são meus benefícios?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_CONECTA_BENEFITS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Beneficios cliente inspira"
    Quando envio a mensagem "Eu sou cliente inspira, quais são meus benefícios?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_INSPIRA_BENEFITS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Beneficios cliente impressiona"
    Quando envio a mensagem "Eu sou cliente inspira, quais são meus benefícios?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_IMPRESSIONA_BENEFITS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Beneficios cliente arrasa"
    Quando envio a mensagem "Eu sou cliente arrasa, quais são meus benefícios?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_ARRASA_BENEFITS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Recuperar senha"
    Quando envio a mensagem "Perdi minha senha, como posso recuperar?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_RECOVER_PASSWORD"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Limites para beneficios"
    Quando envio a mensagem "Existe limite de uso para os benefícios?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_BENEFITS_LIMIT"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Login e senha para o estilo Orbi"
    Quando envio a mensagem "Qual é o meu usuário de login? E qual é a senha?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_LOGIN_PASSWORD"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Portal de informacoes"
    Quando envio a mensagem "Onde eu fico sabendo das promoções exclusivas?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_ESTILO_ANOTHER_QUESTIONS"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat