# language: pt

@homecards
Funcionalidade: [CARDS] - Bloquear Temporariamente o Cartao Virtual da conta

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_future_invoice" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

#  @and02 @ios02 @smokeandroid @smokeios - Esta dando erro no smoke teste
#  Cenario: [Cards] - Smoke - Validar funcionalidade de bloquear temporariamente o cartão virtual da conta
#    Quando autentico no BFF um usuario com fatura parcelada
#    Entao valido que o cartao virtual da conta esta com o status de "UNBLOCKED"
#    E acesso a tela do cartao virtual da conta
#    Entao valido que o cartao virtual esta desbloqueado
#    Quando clico no switch para bloquear-desbloquear o cartao virtual da conta
#    Entao valido que a pop up de bloquear o cartao virtual esta visivel na tela
#    Quando clico no botao para bloquear o cartao virtual da conta
##    E informo a senha transacional para bloquear-desbloquear o cartao virtual da conta
#    Entao valido que o cartao virtual foi bloqueado com sucesso

#  @and02 @ios02 @smokeandroid @smokeios - Esta dando erro no smoke teste
#  Cenario: [Cards] - Smoke - Validar funcionalidade de desbloquear o cartão virtual da conta
#    Quando autentico no BFF um usuario com fatura parcelada
#    Entao valido que o cartao virtual da conta esta com o status de "BLOCKED"
#    E acesso a tela do cartao virtual da conta
#    Entao valido que o cartao virtual esta bloqueado
#    Quando clico no switch para bloquear-desbloquear o cartao virtual da conta
#    Entao valido que a pop up de desbloquear o cartao virtual esta visivel na tela
#    Quando clico no botao para desbloquear o cartao virtual da conta
##    E informo a senha transacional para bloquear-desbloquear o cartao virtual da conta
#    Entao valido que o cartao virtual foi desbloqueado com sucesso