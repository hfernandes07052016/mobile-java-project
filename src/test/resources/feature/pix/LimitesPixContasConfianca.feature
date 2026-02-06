#language: pt


Funcionalidade: [PIX] - Contatos de Confianca - Aumentar e Diminuir limites
  Como: Cliente Orbi Bank
  Quero: Aumentar o valor do Limite maximo transacional diario dos meus Contatos de Confianca
  Para: Ter a visibilidade de cada contato, visualizar as respectivas Contas cadastradas e EDITAR o limite maximo de cada Conta.

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_pix_limit_trustAccounts" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo ser direcionado para a funcionalidade meus limites
    E devo ver as mensagens sobre limites
    E o cliente seleciona a opcao Contatos de Confianca
    E devo ser direcionado para a lista de contatos
    E devo selecionar um contato cadastrado

  @and02 @pix @ios07 @BS609686 @smokeandroid @smokeios
  Cenario: [Pix] - Validar nao sendo possivel alterar limite de confianca
    E devo acessar limites de confianca
    E devo ver a funcionalidade limites de confianca
    Quando eu alterar o limite diario
    Entao nao foi possivel alterar limite de confianca

  @and02 @pix @ios07 @BS609686 @smokeandroid @smokeios
  Cenario: [Pix] - Diminuir limite diario de contas relacionadas
    E devo acessar limites de confianca
    E devo ver a funcionalidade limites de confianca
    Quando eu diminuir o limite diario
    Entao devo ver o limite diario atualizado

  @and02 @pix @ios07 @BS609686 @smokeandroid @smokeios
  Cenario: [Pix] - Aumentar limite diario de contas relacionadas
    E devo acessar limites de confianca
    E devo ver a funcionalidade limites de confianca
    Quando eu aumentar o limite diario
    Entao devo validar o aumento de limite diario solicitado

  @and02 @pix @ios07 @BS609686 @smokeandroid @smokeios
  Cenario: [Pix] - Visualizar pedido de alteracao de limite de confianca
    Quando devo acessar limites de confianca
    Entao devo receber pedido de alteracao de limite