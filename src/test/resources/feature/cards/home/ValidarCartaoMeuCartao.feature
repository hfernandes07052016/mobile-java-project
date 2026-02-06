# language: pt

@homecards
Funcionalidade: [CARDS] - Meu Cartao Home de Cards

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_my_card" e senha "password_my_card" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and05 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar informacao do meu cartao na home de cartoes
    Entao valido que o Cartao Meu Cartao esta sendo mostrado na home de cartoes

  @and06 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar informacao correta do meu cartao na home de cartoes
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto os cartoes desse usuario no BFF
    Entao valido que o Meu Cartao esta sendo mostrado com o nome correto
    E valido que os quatro ultimos digitos do MC estao corretos
