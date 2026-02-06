# language: pt

@homecards
Funcionalidade: [CARDS] - Consultar Transacoes Recentes na Home cartoes

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and04 @ios01 # @smokeandroid @smokeios - Ajustar pois esta com erro
  Cenario: [Cards] - Validar transacoes do meu cartao na home de cartoes
    Quando realizo o swipe para baixo da home
    Entao valido que transacoes recentes estao presentes na home de cartoes

  @and01 @ios01 @integrationios @integrationandroid
  Cenario: [Cards] - Validar valores das transacoes recentes do meu cartao na home de cartoes
    Quando realizo o swipe para baixo da home
    E autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
   Entao valido os valores das transacoes recentes se estao corretos
