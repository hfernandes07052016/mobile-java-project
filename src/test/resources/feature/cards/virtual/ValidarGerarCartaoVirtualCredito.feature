# language: pt

@homecards
Funcionalidade: [CARDS] - Gerar Cartao Virtual de Credito

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    E que me autentico no app Orbi utilizando o usuario criado
    E insiro a senha "687017" e clico em logar

  @and01 @ios01  # @smokeandroid @smokeios - Ajustar pois esta com erro
  Cenario: [Cards] - Validar Tela Gerar Cartao Virtual de Credito
    Quando estou na tela de Home do Orbi
    Quando clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    Entao valido que o titulo da sessao para gerar o cartao virtual de credito esta correto
    E valido que a descricao da sessao para gerar o cartao virtual de credito esta correto
    Quando acesso a tela para gerar o cartao virtual de credito
    Entao valido que a tela de gerar cartao virtual de credito foi carregada com sucesso
    Quando clico em gerar cartao virtual de credito
    E clico em ativar token
    E fecho a modal de ativacao do cartao virtual de credito
    Entao valido que o cartao virtual de credito foi gerado com sucesso

  @and01 @ios01 # @smokeandroid @smokeios - Ajustar pois está com erro
  Cenario: [Cards] - Validar Funcionalidade Copiar Numero Cartao Virtual de Credito
    Quando estou na tela de Home do Orbi
    Quando clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    Entao valido que o titulo da sessao para gerar o cartao virtual de credito esta correto
    Quando acesso a tela para gerar o cartao virtual de credito
    Entao valido que a tela de gerar cartao virtual de credito foi carregada com sucesso
    Quando clico em gerar cartao virtual de credito
    E fecho a modal de ativacao do cartao virtual de credito
    Entao valido que o cartao virtual de credito foi gerado com sucesso
    Quando clico no botao para copiar os dados do cartao virtual de credito
    Entao valido que os dados do cartao virtual de credito foram copiados com sucesso

  @and01 @ios01 # @smokeandroid @smokeios - Ajustar pois está com erro
  Cenario: [Cards] - Validar Funcionalidade Ocultar dados do Cartao Virtual de Credito
    Quando estou na tela de Home do Orbi
    Quando clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    Entao valido que o titulo da sessao para gerar o cartao virtual de credito esta correto
    Quando acesso a tela para gerar o cartao virtual de credito
    Entao valido que a tela de gerar cartao virtual de credito foi carregada com sucesso
    Quando clico em gerar cartao virtual de credito
    E fecho a modal de ativacao do cartao virtual de credito
    Entao valido que o cartao virtual de credito foi gerado com sucesso
    Quando clico no botao para ocultar os dados do cartao virtual de credito
    Entao valido que os dados da tela do cartao virtual de credito foram ocultados

  @and01 @ios01 # @smokeandroid @smokeios @task-133718 - Ajustar pois está com erro
  Cenario: [Cards] - Validar Funcionalidade Bloquear/Desbloquear Cartao Virtual de Credito
    Quando estou na tela de Home do Orbi
    Quando clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    Entao valido que o titulo da sessao para gerar o cartao virtual de credito esta correto
    Quando acesso a tela para gerar o cartao virtual de credito
    Entao valido que a tela de gerar cartao virtual de credito foi carregada com sucesso
    Quando clico em gerar cartao virtual de credito
    E fecho a modal de ativacao do cartao virtual de credito
    Entao valido que o cartao virtual de credito foi gerado com sucesso
    Quando clico no botao para bloquear o cartao virtual de credito
    E confirmo o bloqueio do cartao virtual de credito
    Entao valido que o cartao virtual de credito esta bloqueado
    Quando clico no botao para desbloquear o cartao virtual de credito
    E confirmo o desbloqueio do cartao virtual de credito
    Entao valido que o cartao virtual de credito esta desbloqueado

  @and01 @ios01 # @smokeandroid @smokeios @task-226850 - Ajustar pois está com erro
  Cenario: [Cards] - Validar Funcionalidade Renovar CCV do  Cartao Virtual de Credito
    Quando estou na tela de Home do Orbi
    Quando clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    Entao valido que o titulo da sessao para gerar o cartao virtual de credito esta correto
    Quando acesso a tela para gerar o cartao virtual de credito
    Entao valido que a tela de gerar cartao virtual de credito foi carregada com sucesso
    Quando clico em gerar cartao virtual de credito
    E fecho a modal de ativacao do cartao virtual de credito
    Entao valido que o cartao virtual de credito foi gerado com sucesso
    Quando clico no botao para renovar o cvv do cartao virtual de credito
    Entao confirmo a renovacao do cvv para o cartao virtual de credito

  @and01 @ios01 # @smokeandroid @smokeios - Ajustar pois está com erro
  Cenario: [Cards] - Validar Tela Gerar Cartao Virtual de Credito
    Quando estou na tela de Home do Orbi
    E clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    E autentico no BFF com usuario criado recentemente
    Entao valido que o titulo da sessao para gerar o cartao virtual de credito esta correto
    E valido que a descricao da sessao para gerar o cartao virtual de credito esta correto
    Quando acesso a tela para gerar o cartao virtual de credito
    Entao valido que a tela de gerar cartao virtual de credito foi carregada com sucesso
    Quando clico em gerar cartao virtual de credito
    E clico em ativar token
    E clico em autenticar minha senha
    E informo a senha do cartao
    E clico em Continuar
    E informo a senha transacional para ativar token do cartao virtual de credito da conta
    E fecho a modal de ativacao do cartao virtual de credito
    Entao valido que o cartao virtual de credito foi gerado com sucesso
    E consulto no BFF o cartao virtual de credito criado para esse usuario
    Entao valido que o cartao virtual de credito foi criado corretamente
