# language: pt

@homecards
Funcionalidade: [CARDS] - Ocultados dados do Cartao Virtual

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and01 @ios01 #@smokeandroid @smokeios - Ajustar pois esta com erro
  Cenario: [Cards] - Validar funcionalidade de ocultar dados do cartão virtual da conta na home de cartoes
    Quando clico no botao para ocultar os dados do cartao
    Entao valido que os dados da home de cards foram ocultados

  @and01 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar funcionalidade ocultar dados do cartão virtual na tela do cartao virtual
    Quando autentico no BFF um usuario com fatura parcelada
    E valido que o cartao virtual da conta esta com o status de "UNBLOCKED"
    Quando acesso a tela para gerar o cartao virtual da conta
    E clico no botao para ocultar os dados do cartao
    Entao valido que os dados da tela do cartao virtual foram ocultados