# language: pt

@homecards
Funcionalidade: [CARDS] - Bloquear Temporariamente o Cartao Virtual da conta

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

#  @and02 @ios02 @smokeandroid @smokeios @integrationandroid @integrationios - Esta dando erro no smoke teste
#  Cenario: [Cards] - Smoke/Integration - Validar funcionalidade de renovar cvv do cartao virtual da conta
#    Quando autentico no BFF um usuario com fatura parcelada
#    E valido que o cartao virtual da conta esta com o status de "UNBLOCKED"
#    E acesso a tela do cartao virtual da conta
#    E clico no botao para renovar o cvv do cartao
#    Entao valido que a pop up de renovar o codigo de seguranca do cartao virtual esta visivel na tela
#    Quando clico em renovar Codigo de Seguranca
#    Entao valido que o cvv foi renovado com sucesso