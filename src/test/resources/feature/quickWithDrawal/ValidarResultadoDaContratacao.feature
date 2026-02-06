# language: pt

@saquerapido @hiringresults

Funcionalidade: [SAQUE_RAPIDO] - Validar Tela Resultado da Contratacao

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

   @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Validar fluxo prosseguir Contratacao
    Quando clico em Li e Aceito as Condicoes e Valores Apresentados
    E clico em Finalizar a Contratacao
    Entao valido que a tela motivo do Saque e exibida

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Validar direcionamento botao Simular Novamente
    Quando clico no botao Simular Novamente
    Entao valido que sou direcionado para tela de Valor do Saque

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Validar detalhes do CET
    Quando clico em Detalhes do custo Efetivo Total
    Entao valido que deve ser exibido os detalhes do CET

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Prosseguir na Contratacao sem aceitar os termos
    Quando estou na tela condicoes do saque
    E clico em Finalizar a Contratacao
    Entao valido que permaneco na tela condicoes do saque






