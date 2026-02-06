# language: pt

@homecards
Funcionalidade: [CARDS] - Melhor Dia de Compra na Home de Cartoes

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "bff_username_with_future_invoice" e senha "moble_bff_password" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and06 @ios01 @smokeios @smokeandroid
  Cenario: [Cards] - Validar informacao da data do melhor dia de compra na home cartoes
    Entao valido que a data do melhor dia para compra esta presente na tela na home cartoes

  @and06 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar data correta do melhor dia de compra na home cartoes
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
    Entao valido se data do melhor dia para compra na home de cartoes esta correto