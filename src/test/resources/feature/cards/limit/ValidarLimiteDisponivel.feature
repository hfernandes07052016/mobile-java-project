# language: pt

@homecards
Funcionalidade: [CARDS] - Limite Disponivel na Home de Cartoes - Visualizar Melhor dia de Compra

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "moble_bff_password" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and06 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar informacao de limite disponivel/Melhor dia de compra na home cartoes
    Entao valido que a informacao do valor de limite disponivel esta presente na home de cartoes
    E valido que a data do melhor dia para compra esta presente na tela na home cartoes

  @and06 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar valor correto do limite disponivel/Data Melhor dia de compra na home cartoes
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
    Entao valido que o valor do limite disponivel presente na tela da home de cartoes esta correto
    E valido se data do melhor dia para compra na home de cartoes esta correto

  @and07 @ios08 @smokeandroid @smokeios
  Cenario: [Cards] - Ativar ajuste automatico de limite
    Dado autentico no BFF com usuario valido
    Quando a partir da BFF executo a requisicao para "false" o aumento automatico limite do cartao Multi App
    Quando clico no botao "Limite"
    E clico para habilitar o ajuste automatico de limite
    Entao valido que o ajuste automatico de limite foi ativado com sucesso
