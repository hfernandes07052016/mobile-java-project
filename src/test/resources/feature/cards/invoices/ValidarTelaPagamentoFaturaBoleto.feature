# language: pt

@homecards
Funcionalidade: [CARDS] - Validar Tela Pagamento de Fatura por Boleto

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

# Comentado devido ao BUG: 4444823 - Endpoint de Faturas por Status esta omitindo fatura fechada

#  @and02 @ios02 @smokeandroid @smokeios
#  Cenario: [Cards] - Validar Tela de Pagamento de Fatura / Opcao Boleto - Fluxo do Botao Pagar Fatura
#    Quando estou na tela de Home do Orbi
#    E clico no botao do menu Cartoes
#    Entao valido estou na tela de Home de Cartoes
#    Quando clico no botao pagar para para abrir a tela de pagamento
#    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
#    Quando clico na opcao "Gerar Boleto" para abrir a tela de pagamento
#    Entao valido que a tela de pagamento da fatura por boleto foi carregada com sucesso

#  @and02 @ios02 @smokeandroid @smokeios
#  Cenario: [Cards] - Validar Tela de Pagamento de Fatura / Opcao Boleto - Fluxo da Tela de Fatura Fechada
#    Quando estou na tela de Home do Orbi
#    E clico no botao do menu Cartoes
#    Entao valido estou na tela de Home de Cartoes
#    Quando clico para abrir a tela de fatura fechada
#    E clico em pagar fatura
#    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
#    Quando clico na opcao "Gerar Boleto" para abrir a tela de pagamento
#    Entao valido que a tela de pagamento da fatura por boleto foi carregada com sucesso

#  @and02 @ios02 @smokeandroid @smokeios - Esta dando erro no smoke teste
#  Cenario: [Cards] - Validar Tela de Pagamento de Fatura / Opcao Boleto -  Fluxo da Tela de Historico de Fatura
#    Quando estou na tela de Home do Orbi
#    E clico no botao do menu Cartoes
#    E estou na tela de Home de Cartoes
#    Entao valido que o botao "Faturas" do carrossel esta presente na tela
#    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
#    Entao valido que a lista do historico de faturas esta sendo apresentado na tela
#    Quando clico na primeira fatura fechada para abrir a tela dos detalhes da fatura
#    Entao valido que a tela de fatura fechada foi carregada com sucesso
#    Quando clico em pagar fatura
#    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
#    Quando clico na opcao "Gerar Boleto" para abrir a tela de pagamento
#    Entao valido que a tela de pagamento da fatura por boleto foi carregada com sucesso

  @and02 @ios02 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Valores na tela de Boleto Gerado da Fatura Fechada - Fluxo do Botao Pagar Fatura
    Quando estou na tela de Home do Orbi
    E clico no botao do menu Cartoes
    E autentico no BFF com usuario valido
    E consulto a home de cards no BFF
    E no BFF consulto os dados do boleto gerado para a fatura fechada
    Entao valido estou na tela de Home de Cartoes
    Quando clico no botao pagar para para abrir a tela de pagamento
    E clico na opcao "Gerar Boleto" para abrir a tela de pagamento
    Entao valido que o valor total da fatura fechada na tela do boleto gerado esta correto
    E valido que valor de pagamento minimo da fatura fechada na tela do boleto gerado esta correto
    E valido que a data de vencimento da fatura fechada na tela do boleto gerado esta correto
    E valido que a linha digital do boleto na tela do boleto gerado esta correta

  @and02 @ios02 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Valores na tela de Boleto Gerado da Fatura Fechada - Fluxo da Tela de Fatura Fechada
    Quando estou na tela de Home do Orbi
    E clico no botao do menu Cartoes
    E autentico no BFF informando o usuario "99530900848"
    E consulto a home de cards no BFF
    E no BFF consulto os dados do boleto gerado para a fatura fechada
    Entao valido estou na tela de Home de Cartoes
    Quando clico para abrir a tela de fatura fechada
    E clico em pagar fatura
    E clico na opcao "Gerar Boleto" para abrir a tela de pagamento
    Entao valido que o valor total da fatura fechada na tela do boleto gerado esta correto
    E valido que valor de pagamento minimo da fatura fechada na tela do boleto gerado esta correto
    E valido que a data de vencimento da fatura fechada na tela do boleto gerado esta correto
    E valido que a linha digital do boleto na tela do boleto gerado esta correta

#  @and02 @ios02 @smokeandroid - Esta dando erro no smoke teste
#  Cenario: [Cards] - Validar Valores na tela de Boleto Gerado da Fatura Fechada - Fluxo da Tela de Historico de Fatura
#    Quando estou na tela de Home do Orbi
#    E clico no botao do menu Cartoes
#    E estou na tela de Home de Cartoes
#    Entao valido que o botao "Faturas" do carrossel esta presente na tela
#    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
#    Entao valido que a lista do historico de faturas esta sendo apresentado na tela
#    Quando clico na primeira fatura fechada para abrir a tela dos detalhes da fatura
#    Entao valido que a tela de fatura fechada foi carregada com sucesso
#    Quando clico em pagar fatura
#    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
#    Quando clico na opcao "Gerar Boleto" para abrir a tela de pagamento
#    Entao valido que o valor total da fatura fechada na tela do boleto gerado esta correto
#    E valido que valor de pagamento minimo da fatura fechada na tela do boleto gerado esta correto
#    E valido que a data de vencimento da fatura fechada na tela do boleto gerado esta correto
#    E valido que a linha digital do boleto na tela do boleto gerado esta correta

