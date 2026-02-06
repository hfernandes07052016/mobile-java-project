# language: pt

@homecards
Funcionalidade: [CARDS] - Validar Tela Historico de Faturas

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_my_card" e senha "password_my_card" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and06 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar Tela Historico Faturas
    Entao valido que o botao "Faturas" do carrossel esta presente na tela
    E clico no atalho do carrossel "Faturas" na tela "Cartões"
    Entao valido que o botao Faturas Futuras esta sendo apresentado na tela
    E valido que a lista do historico de faturas esta sendo apresentado na tela

  @and06 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar botao para download do PDF da Fatura para as Faturas Pagas
    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
    E valido que a lista do historico de faturas esta sendo apresentado na tela
    E clico para abrir uma fatura paga
    Entao valido que o botao para download do PDF esta sendo exibido

  @and06 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Valores das Faturas na tela de Historico Faturas
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto o historico de faturas no BFF
    E clico no atalho do carrossel "Faturas" na tela "Cartões"
    Entao valido que a data das faturas estao sendo corretas
    E valido que o valor das faturas estao sendo mostrados de forma correta
    E valido que o status das faturas estao sendo mostrados de forma correta