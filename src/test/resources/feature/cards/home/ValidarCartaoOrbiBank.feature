# language: pt

@homecards
Funcionalidade: [CARDS] - Meu Cartao OrbiBank de Home de Cards

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_orbi_bank_card" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes

  @and05 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar informacao do cartao Orbi Bank na home de cartoes
    Entao valido que o Cartao Orbi Bank esta sendo mostrado na home de cartoes

  @and01 @ios01
  Cenario: [Cards] - Validar Funcionalidade Renovar CCV do Cartao Multiplo OrbiBank
    Quando clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    Entao valido que o titulo da sessao para gerar o cartao virtual Multiplo OrbiBank esta correto
    Quando acesso a tela para gerar o cartao virtual de credito
    Entao valido que a tela de gerar cartao virtual MultiApp OrbiBank foi carregada com sucesso
    Quando clico no botao para renovar o cvv do cartao virtual de credito
    Entao confirmo a renovacao do cvv para o cartao virtual Multiplo OrbiBank

  @and01 @ios01
  Cenario: [Cards] - Validar Funcionalidade Bloquear/Desbloquear Cartao Virtual MultiApp OrbiBank
    Quando clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    Entao valido que o titulo da sessao para gerar o cartao virtual Multiplo OrbiBank esta correto
    Quando acesso a tela para gerar o cartao virtual de credito
    E clico no botao para bloquear o cartao virtual de credito
    E confirmo o bloqueio do cartao virtual de credito
    Entao valido que o cartao virtual MultiApp OrbiBank esta bloqueado
    Quando clico no botao para desbloquear o cartao virtual de credito
    E confirmo o desbloqueio do cartao MultiApp OrbiBank
    Entao valido que o cartao virtual de credito esta desbloqueado

  @and01 @ios01 @smokeios
  Cenario: [Cards] - Validar Funcionalidade Consultar Cartao Virtual MultiApp OrbiBank
    Quando clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    Entao valido que o titulo da sessao para gerar o cartao virtual Multiplo OrbiBank esta correto
    Quando acesso a tela para gerar o cartao virtual de credito
    Entao valido que a tela do cartao virtual MultiApp OrbiBank foi carregada com sucesso
