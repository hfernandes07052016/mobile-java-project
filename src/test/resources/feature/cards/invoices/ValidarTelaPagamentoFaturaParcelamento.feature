# language: pt
  # PBI: 458411 - [Android] Exibir opções de parcelamento
  # PBI: 442062 - [iOS] Exibir opções de parcelamento

@homecards
Funcionalidade: [CARDS] - Validar Opcoes Planos de Parcelamento da Fatura

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

     # Comentado devido ao BUG: 4444823 - Endpoint de Faturas por Status esta omitindo fatura fechada

#  @and02 @ios02 @smokeandroid @smokeios
#  Cenario: [Cards] - Validar Tela de Plano de Parcelamento da Fatura / Opcoes Parc. - Fluxo do Botao Pagar Fatura
#    Quando clico no botao pagar para para abrir a tela de pagamento
#    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
#    Quando clico na opcao "Quero parcelar minha fatura ›" para abrir a tela de pagamento
#    Entao valido que a tela de opcoes de parcelamento foi carregada com sucesso

#  @and02 @ios02 @smokeandroid @smokeios
#  Cenario: [Cards] - Validar Tela de Plano de Parcelamento da Fatura / Opcoes Parc. - Fluxo da Tela de Fatura Fechada
#    Quando clico para abrir a tela de fatura fechada
#    E clico em pagar fatura
#    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
#    Quando clico na opcao "Quero parcelar minha fatura ›" para abrir a tela de pagamento
#    Entao valido que a tela de opcoes de parcelamento foi carregada com sucesso

  @and02 @ios02 # @smokeandroid @smokeios - Ajustar pois está com erro
  Cenario: [Cards] - Validar Tela de Plano de Parcelamento da Fatura / Opcoes Parc. - Fluxo da Tela de Historico de Fatura
    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
    Entao valido que a lista do historico de faturas esta sendo apresentado na tela
    Quando clico na primeira fatura fechada para abrir a tela dos detalhes da fatura
    Entao valido que a tela de fatura fechada foi carregada com sucesso
    Quando clico em pagar fatura
    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
    Quando clico na opcao "Quero parcelar minha fatura ›" para abrir a tela de pagamento
    Entao valido que a tela de opcoes de parcelamento foi carregada com sucesso

    # Comentado devido ao BUG: 4444823 - Endpoint de Faturas por Status esta omitindo fatura fechada

#  @and02 @ios02 @integrationandroid @integrationios
#  Cenario: [Cards] - Validar Tela de Plano de Parcelamento da Fatura / Opcoes Parc. - Fluxo do Botao Pagar Fatura
#    Quando estou na tela de Home do Orbi
#    E clico no botao do menu Cartoes
#    E autentico no BFF um usuario com fatura futura
#    E consulto a home de cards no BFF
#    E no BFF consulto os planos de parcelamento para a fatura fechada
#    Entao valido estou na tela de Home de Cartoes
#    Quando clico no botao pagar para para abrir a tela de pagamento
#    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
#    Quando clico na opcao "Parcelar Fatura" para abrir a tela de pagamento
#    Entao valido que o valor da entrada esta correto
#    E valido que o valor da parcela esta correto
#    E valido que o valor original da fatura esta correto
#    E valido que o valor total da fatura com juros esta correto
#    E valido na opcao de parcela que o valor da parcela esta correto
#    E valido na opcao de parcela que o valor total da fatura com juros esta correto

#  @and02 @ios02 @integrationandroid @integrationios
#  Cenario: [Cards] - Validar Tela de Plano de Parcelamento da Fatura / Opcoes Parc. - Fluxo da Tela de Fatura Fechada
#    Quando estou na tela de Home do Orbi
#    E clico no botao do menu Cartoes
#    E autentico no BFF um usuario com fatura futura
#    E consulto a home de cards no BFF
#    E no BFF consulto os planos de parcelamento para a fatura fechada
#    Entao valido estou na tela de Home de Cartoes
#    Quando clico para abrir a tela de fatura fechada
#    E clico em pagar fatura
#    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
#    Quando clico na opcao "Parcelar Fatura" para abrir a tela de pagamento
#    Entao valido que o valor da entrada esta correto
#    E valido que o valor da parcela esta correto
#    E valido que o valor original da fatura esta correto
#    E valido que o valor total da fatura com juros esta correto
#    E valido na opcao de parcela que o valor da parcela esta correto
#    E valido na opcao de parcela que o valor total da fatura com juros esta correto

  @and02 @ios02 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Tela de Plano de Parcelamento da Fatura / Opcoes Parc. - Fluxo da Tela de Historico de Fatura
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
    E no BFF consulto os planos de parcelamento para a fatura fechada
    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
    Entao valido que a lista do historico de faturas esta sendo apresentado na tela
    Quando clico na primeira fatura fechada para abrir a tela dos detalhes da fatura
    Entao valido que a tela de fatura fechada foi carregada com sucesso
    Quando clico em pagar fatura
    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
    Quando clico na opcao "Quero parcelar minha fatura ›" para abrir a tela de pagamento
    Entao valido que o valor da entrada esta correto
    E valido que o valor da parcela esta correto
    E valido que o valor original da fatura esta correto
    E valido que o valor total da fatura com juros esta correto
    E valido na opcao de parcela que o valor da parcela esta correto
    E valido na opcao de parcela que o valor total da fatura com juros esta correto

  # TODO validar no BFF fatura fechada que nao esta abrindo

#  @and02 @ios02 @smokeandroid
#  Cenario: [Cards] - Validar Tela de Plano de Parcelamento da Fatura / Opcoes Parc. - Fluxo da Tela de Historico de Fatura
#    Quando estou na tela de Home do Orbi
#    E clico no botao do menu Cartoes
#    E autentico no BFF um usuario com fatura futura
#    E consulto a home de cards no BFF
##    E no BFF consulto os planos de parcelamento para a fatura fechada
#    Entao valido estou na tela de Home de Cartoes
#    E valido que o botao "Faturas" do carrossel esta presente na tela
#    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
#    Entao valido que a lista do historico de faturas esta sendo apresentado na tela
#    Quando clico na primeira fatura fechada para abrir a tela dos detalhes da fatura
#    Entao valido que a tela de fatura fechada foi carregada com sucesso
#    Quando clico em pagar fatura
#    E no BFF consulto os planos de parcelamento para a fatura fechada
#    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
#    Quando clico na opcao "Parcelar Fatura" para abrir a tela de pagamento
#    E clico na segunda opcao de parcela
#    Entao valido que o valor da segunda parcela esta correto



