# language: pt

@homecards
Funcionalidade: [CARDS] - Validar Tela Fatura Aberta

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

#  @and01 @ios01 @smokeandroid @smokeios - Esta dando erro no smoke teste
#  Cenario: [Cards] - Smoke - Validar Tela de Fatura Aberta
#    Quando clico para abrir a tela de fatura aberta
#    Entao valido que a tela de fatura aberta foi carregada com sucesso

  @and01 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Valores da Fatura Aberta e Resumo da Fatura na tela da Fatura Aberta
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
    E no BFF consulto a fatura aberta pela data
    E clico para abrir a tela de fatura aberta
    Entao valido que o valor da fatura aberta presente na tela de fatura esta correto
    E valido que a data do fechamento da fatura esta correta
    E valido que o valor da fatura anterior esta correto
    E valido que o valor de Pagamentos-Creditos esta correto
    E valido que o valor de Compras-Debitos esta correto