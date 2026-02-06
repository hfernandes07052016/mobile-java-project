# language: pt

@homecards
Funcionalidade: [CARDS] - Validar Tela Fatura Futura

#  @ios01 @and01 @smokeandroid @smokeios @pbi-457996 - Esta dando erro no smoke teste
#  Cenario: [Cards] - Smoke - Validar Tela Fatura Futura Vazia
#    Dado que estou logado no app Orbi com usuario "default_user_cards" e senha "default_password_cards" e estou na tela Home
#    E clico no botao do menu Cartoes
#    E estou na tela de Home de Cartoes
#    Entao valido que o botao "Faturas" do carrossel esta presente na tela
#    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
#    E clico no botao Ver Fatura Futura para abrir a tela de fatura futura
#    Entao valido que a tela de Fatura Futura esta mostrando a mensagem de listagem de faturas vazia

  @ios01 @and01 # @smokeandroid @smokeios - Ajustar pois está com erro
  Cenario: [Cards] - Validar Tela Fatura Futura
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_future_invoice" e senha "default_password_cards" e estou na tela Home
    E clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    Entao valido que o botao "Faturas" do carrossel esta presente na tela
    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
    E clico no botao Ver Fatura Futura para abrir a tela de fatura futura
    Entao valido que a tela de fatura futura foi carregada com sucesso

  @ios01 @and01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Tela Fatura Futura
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_future_invoice" e senha "default_password_cards" e estou na tela Home
    E clico no botao do menu Cartoes
    E autentico no BFF um usuario com fatura futura
    E consulto as faturas futuras no BFF
    E estou na tela de Home de Cartoes
    Entao valido que o botao "Faturas" do carrossel esta presente na tela
    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
    E clico no botao Ver Fatura Futura para abrir a tela de fatura futura
    Entao valido que a data das faturas futuras estao sendo mostradas de forma correta
    E valido que o valor das faturas futuras estao sendo mostrados de forma correta
    E valido que o status das faturas futuras estao sendo mostrados de forma correta