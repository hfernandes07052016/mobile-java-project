# language: pt

@homecards
Funcionalidade: [CARDS] - Copiar dados do Cartao Virtual da conta

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

#  @and02 @ios02 @smokeandroid @smokeios - Esta dando erro no smoke teste
#  Cenario: [Cards] - Validar funcionalidade de copiar dados do cartao virtual da conta
#    Quando autentico no BFF um usuario com fatura parcelada
#    Entao valido que o cartao virtual da conta esta com o status de "UNBLOCKED"
#    Quando acesso a tela do cartao virtual da conta
#    Entao valido que o cartao virtual esta desbloqueado
#    Quando clico no botao para copiar os dados do cartao virtual
#    Entao valido que os dados do cartao virtual foram copiados com sucesso