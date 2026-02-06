# language: pt

  @saquerapido @quickwithdrawalhome

  Funcionalidade: [SAQUE_RAPIDO] - Exibir home de emprestimos
  Como um cliente Orbi
  Quero ver informacoes sobre emprestimos
  Para que eu possa adquirir um emprestimo

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app

  @and02 @ios01 @smokeios @quickwithdrawalhomeios @quickwithdrawalhomeandroid
  Cenario: [SAQUE_RAPIDO] - Validar direcionamento para o fluxo de 'Como funciona?'
    E que estou logado no app Orbi com usuario "username_client_with_limit" e senha "mobile_bff_password_SaqueRapido"
    E navego ate a home de emprestimos
    Quando clico em Como funciona?
    Entao sou direcionado para a tela com as dicas de como funciona o Saque Rapido

  @and02 @ios01 @smokeios @quickwithdrawalhomeios @quickwithdrawalhomeandroid
  Cenario: [SAQUE_RAPIDO] - Validar comportamento do card de saque rapido para cliente sem limite
    E que estou logado no app Orbi com usuario "username_client_without_limit" e senha "mobile_bff_password_SaqueRapido"
    Quando navego ate a home de emprestimos
    Entao o limite de Saque e apresentado zerado
    E o botao simular esta desabilitado

  @and02 @ios01 @smokeandroid @smokeios @quickwithdrawalhomeios @quickwithdrawalhomeandroid
  Cenario: [SAQUE_RAPIDO] - Iniciar simulacao de Saque Rapido a partir da tela de menu do Saque Rapido
    E que estou logado no app Orbi com usuario "username_client_with_limit" e senha "mobile_bff_password_SaqueRapido"
    Quando navego ate a home de emprestimos
    E clico no botao Simular
    Entao a tela escolha do Valor do Saque e apresentada

  @and02 @ios01 @smokeandroid @smokeios @recentcontractsios @recentcontractsandroid
  Cenario: [SAQUE_RAPIDO] - Validar Exibir Contrato
    E que estou logado no app Orbi com usuario "username_client_with_limit" e senha "mobile_bff_password_SaqueRapido"
    Quando navego ate a home de emprestimos
    Entao valido que a data do contrato esta presente na tela
    E valido que o valor do saque contatado esta presente na tela
    E valido o status do contrato esta presente na tela