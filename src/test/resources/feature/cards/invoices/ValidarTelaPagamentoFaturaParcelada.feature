# language: pt

@homecards
Funcionalidade: [CARDS] - Validar Tela de Pagamento por boleto da Fatura Parcelada

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and06 @ios03 # @smokeandroid @smokeios - Ajustar pois esta com erro
  Cenario: [Cards] - Validar Tela de Exibir Boleto / Opcao Boleto -  Fluxo da Tela de Historico de Fatura
    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
    Entao valido que a lista do historico de faturas esta sendo apresentado na tela
    Quando clico na primeira fatura fechada para abrir a tela dos detalhes da fatura
    Entao valido que a tela de fatura fechada foi carregada com sucesso
    Quando clico em pagar fatura
    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
    Quando clico na opcao "Quero parcelar minha fatura ›" para abrir a tela de pagamento
    Entao valido que a tela de opcoes de parcelamento foi carregada com sucesso
    Quando clico na segunda opcao de parcela
    E clico no botao Gerar Boleto
    Entao valido que a tela de exibir boleto foi carregada com sucesso

  @ios03 @and06 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Valor Tela Pagamento Fatura Parcelada -  Fluxo da Tela de Historico de Fatura
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
    E no BFF consulto os planos de parcelamento para a fatura fechada com a data "2022-03-18"
    Entao valido que o botao "Faturas" do carrossel esta presente na tela
    Quando clico no atalho do carrossel "Faturas" na tela "Cartões"
    Entao valido que a lista do historico de faturas esta sendo apresentado na tela
    Quando clico na primeira fatura fechada para abrir a tela dos detalhes da fatura
    Entao valido que a tela de fatura fechada foi carregada com sucesso
    Quando clico em pagar fatura
    Entao valido que a tela de opcao de pagamento da fatura foi carregada com sucesso
    Quando clico na opcao "Quero parcelar minha fatura ›" para abrir a tela de pagamento
    Entao valido que a tela de opcoes de parcelamento foi carregada com sucesso
    E clico no botao Gerar Boleto
    Entao valido que o valor da entrada esta correto na tela de pagamento de fatura parcelada
    E valido que o codigo do boleto esta correta na tela de pagamento de fatura parcelada
    E valido que o numero de parcelas selecionadas esta correto na tela de pagamento de fatura parcelada
    E valido que o valor original esta correto na tela de pagamento de fatura parcelada
    E valido que o valor total com juros esta correto na tela de pagamento de fatura parcelada
    E valido que o IOF esta correto na tela de pagamento de fatura parcelada
    E valido que o Juros ao mes esta correto na tela de pagamento de fatura parcelada
    E valido que o CET ao ano esta correto na tela de pagamento de fatura parcelada