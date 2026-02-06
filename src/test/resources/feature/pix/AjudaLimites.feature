#language: pt


Funcionalidade: [PIX] - Tela de Ajuda Limites Pix
  Como: Cliente Orbi Bank
  Quero: consultar a Tela de Ajuda
  Para: Para ter informacoes referente aos limites e horarios da minha conta

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_1" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo ser direcionado para a funcionalidade meus limites

  @and02 @pix @ios07 @BS602416 @smokeandroid @smokeios
  Cenario: [Pix] - Visualizar informacoes de horarios e limites na tela de ajuda
    Quando eu acessar a funcionalidade ajuda
    Entao devo ser direcionado para a funcionalidade de ajuda
    E devo ver os horarios de transacoes
    E devo ver informacoes de horarios
    E devo ver informacoes de limites
    E devo ver informacoes de contatos de confianca