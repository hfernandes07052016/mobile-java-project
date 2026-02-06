# language: pt

@homecards
Funcionalidade: [CARDS] - Validar Tela de Limite Total

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "moble_bff_password" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar Tela Limite Total
    Entao valido que o botao "Limite" do carrossel esta presente na tela
    E clico no atalho do carrossel "Limite" na tela "Cartões"
    Entao valido que a tela do limite disponivel foi carregada com sucesso

  @and02 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Valores na Tela de Limite Total
    Quando autentico no BFF um usuario com fatura parcelada
    E consulto a home de cards no BFF
    Entao valido que o botao "Limite" do carrossel esta presente na tela
    Quando clico no atalho do carrossel "Limite" na tela "Cartões"
    E valido que o valor do limite disponivel para uso esta correto
    E valido que o valor do limite total esta correto