# language: pt

@saquerapido @reason

Funcionalidade: [SAQUE_RAPIDO] - Validar Tela Motivo do Saque

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_client_with_limit" e senha "mobile_bff_password_SaqueRapido"
    E navego ate a home de emprestimos
    E clico no botao Simular
    E informo no input o valor R$ "50,00" na tela Valor do Saque
    E avanco no fluxo de Simulacao do Saque
    E avanco no fluxo escolha das parcelas
    E avanco no fluxo Resultado da Simulacao
    E avanco no fluxo de Contratacao

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [Saque_Rapido] - Validar campo inserir motivo
    Quando clico em Outros na tela motivo do saque
    Entao valido que o campo para inserir Motivo do Saque e exibido

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [Saque_Rapido] - Validar fluxo finalizar Contratacao
    Quando clico em Pular na tela Motivo do Saque
    Entao valido que a mensagem "Seu pedido está sendo processado e, caso esteja tudo certo, o valor será creditado em até 1h na sua conta Orbi" e exibida na tela

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [Saque_Rapido] - Validar o redirecionamento do botao Sair
    Quando clico em Solucionar Dividas
    E clico em avancar
    E clico em Sair
    Entao sou direcionado para a home de emprestimos


