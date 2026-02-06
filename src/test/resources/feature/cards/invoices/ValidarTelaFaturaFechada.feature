# language: pt

@homecards
Funcionalidade: [CARDS] - Validar Tela Fatura Fechada

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

 # Comentado devido ao BUG: 4444823 - Endpoint de Faturas por Status esta omitindo fatura fechada

#  @and02 @ios02 @smokeandroid @smokeios
#  Cenario: [Cards] - Validar Tela de Fatura Fechada
#    Quando clico para abrir a tela de fatura fechada
#    Entao valido que a tela de fatura fechada foi carregada com sucesso

#  @and02 @ios03 @smokeandroid @smokeios - Esta dando erro no smoke teste
#  Cenario: [Cards] - Validar Download PDF da Fatura Fechada - Fluxo da Tela de Historico de Fatura
#    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
#    Entao valido que a lista do historico de faturas esta sendo apresentado na tela
#    Quando clico na primeira fatura fechada para abrir a tela dos detalhes da fatura
#    Entao valido que a tela de fatura fechada foi carregada com sucesso
#    Quando clico no botao para baixar o pdf da fatura
#    Entao valido que a opcao para salvar o pdf foi carregada com sucesso

  @and02 @ios03 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Valores da Fatura Fechada e Resumo da Fatura na tela da Fatura Fechada
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
    E no BFF consulto a fatura fechada pela data
    E clico para abrir a tela de fatura fechada
    Entao valido que o valor da fatura fechada presente na tela de fatura esta correto
    E valido que o valor de pagamento minino da fatura fechada esta correto
    E valido que a data de vencimento da fatura fechada esta correta
    E valido que o valor da fatura fechada anterior esta correto
    E valido que o valor de Pagamentos-Creditos da fatura fechada esta correto
    E valido que o valor de Compras-Debitos da fatura fechada esta correto

