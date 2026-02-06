# language: pt

@homecards
Funcionalidade: [CARDS] - Fatura Aberta na Home de Cartoes

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "moble_bff_password" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and06 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar informacao de Fatura Aberta na home cartoes
    Entao valido que o valor da fatura aberta esta presente na tela
    E valido que o texto de fechamento da fatura esta presente na tela

  @and06 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar valor correto da Fatura Aberta na home cartoes
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
    Entao valido que o valor da fatura aberta presente na tela da home de cartoes esta correto
    E valido que o texto de fechamento da fatura esta presente na tela da home de cartoes esta correto
