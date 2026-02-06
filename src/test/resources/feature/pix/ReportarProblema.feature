#language: pt


Funcionalidade: [PIX] - Reportar problema
  Como: Cliente Orbi Bank
  Quero: Acessar o menu reportar problema
  Para: para ter canais de ajuda no SAC, Ouvidoria e Banco Central

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_1" e senha "password_pix" e estou na tela Pix

  @and02 @pix @ios07 @BS605410 @smokeandroid @smokeios
  Cenario: [Pix] - Validar dados e funcionamento de contatar o SAC
    Quando acessar a funcao reportar um problema
    Entao devo ser direcionado para a funcionalidade reportar um problema
    E devo ver dados de sac
    E devo validar o funcionamento de contatar o sac

  @and02 @pix @ios07 @BS605410 @smokeandroid @smokeios
  Cenario: [Pix] - Validar dados e funcionamento de contatar a Ouvidoria
    Quando acessar a funcao reportar um problema
    Entao devo ser direcionado para a funcionalidade reportar um problema
    E devo ver dados de Ouvidoria
    E devo validar o funcionamento de contatar a ouvidoria

  @and02 @pix @ios07 @BS605410 @smokeandroid @smokeios
  Cenario: [Pix] - Validar dados e funcionamento de contatar a Ouvidoria do BCB
    E acessar a funcao reportar um problema
    E devo ver dados de Banco Central
    E devo ver texto do Banco Central
    Quando acessar a funcionalidade bcb
    Entao devo ver dados para contatar o bcb
    E devo validar o funcionamento de contatar a Ouvidoria do bcb

  @and02 @pix @ios07 @BS605410 @smokeandroid @smokeios
  Cenario: [Pix] - Validar dados e funcionamento de contatar o BCB
    E acessar a funcao reportar um problema
    E devo ver dados de Banco Central
    E devo ver texto do Banco Central
    Quando acessar a funcionalidade bcb
    Entao devo ver dados para contatar o bcb
    E devo validar o funcionamento de contatar o bcb

  @and02 @pix @ios07 @BS605410 @smokeandroid @smokeios
  Cenario: [Pix] - Validar dados do BCB apos acionar o botao x
    E acessar a funcao reportar um problema
    E devo ver dados de Banco Central
    E devo ver a funcionalidade bcb
    Quando acionar o botao x
    Entao devo ver dados de Banco Central