# language: pt

@home
  Funcionalidade: [HOME] - Verificar mensagem no mural de notificacoes da home
    Como cliente Orbi
    Quero acessar o mural de notificacoes
    Para visualizar as mensagens recebidas

    @and02 @ios07 @integrationandroid @integrationios
    Cenario: [Home] - Verificar notificacoes de mensagem no mural da home
      Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
      E que o cliente que possui conta passe pela tela de boas vindas do app
      E a cliente insere o cpf "80821680722"
      E insiro a senha em uma conta existente "751359" e clico em logar
      E envio uma mensagem para o mural de notificacoes
#      E clico no botao ok do banner de redimento automatico da conta
      E que possuo uma mensagem no mural de notificacoes
      Quando clico no botao Perfil do Usuario na Home
      E clico no botao de notificacoes
      E visualizo o horario da mensagem mais recente
      Quando clico na mensagem mais recente
      E valido a mensagem enviada
      Quando retorno para a tela anterior de notificacoes
      Entao entao deleto a mensagem mais recente do mural de notificacoes
      E valido o texto de que nao possuo novas mensagens "Poxa, você não possui notificações."

    @and02 @ios07 @integrationandroid @integrationios
    Cenario: [Home] - Verificar notificacoes de mensagem no mural da home - cliente nao possui novas mensagens
      Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
      E que o cliente que possui conta passe pela tela de boas vindas do app
      E a cliente insere o cpf "80821680722"
      E insiro a senha em uma conta existente "751359" e clico em logar
#      E clico no botao ok do banner de redimento automatico da conta
      E que nao possuo uma mensagem no mural de notificacoes
      Quando clico no botao Perfil do Usuario na Home
      E clico no botao de notificacoes
      Entao valido o texto de que nao possuo novas mensagens "Poxa, você não possui notificações."
