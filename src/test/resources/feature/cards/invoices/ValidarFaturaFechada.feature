# language: pt

@homecards
Funcionalidade: [CARDS] - Fatura Fechada na Home de Cartoes

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and02 @ios01 # @smokeandroid @smokeios - Ajustar pois está com erro
  Cenario: [Cards] - Validar informacao de Fatura Fechada na home de cartoes
    Entao valido o titulo de "Fatura Fechada" na home de cartoes
    E valido que o valor da fatura fechada esta presente na tela
    E valido o o texto do vencimento vencimento da fatura esta presente na tela

  @and02 @ios02 @integrationandroid @integrationios
  Cenario: [Cards] - Validar valor correto da Fatura Fechada na home cartoes
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
    Entao valido que o valor da fatura fechada presente na tela da home de cartoes esta correto
    E valido que o texto de vencimento da fatura esta presente na tela da home de cartoes esta correto
