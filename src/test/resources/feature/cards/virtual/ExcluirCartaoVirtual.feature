# language: pt

@multiapp
Funcionalidade: [CARDS] - Excluir Cartao Virtual

  Contexto: Logar - Acesso o Orbi com um usuario
    Quando autentico no bff com usuario multiplo
    E executo a requisicao para criar o cartao do tipo "VIRTUAL_MULTI_APP" com a flag de bloqueio "false"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_orbi_bank_card" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and01 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar funcionalidade de excluir cartao virtual
    Quando acesso a tela do cartao virtual
    E clico no botao para excluir o cartao virtual
    E na modal de confirmacao clico para confirmar a exclusao do cartao virtual
    Entao confirmo que o cartao virtual foi excluido