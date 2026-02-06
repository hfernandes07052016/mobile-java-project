# language: pt

@saquerapido @resultsimulation

Funcionalidade: [SAQUE_RAPIDO] - Validar Resultado da Simulação

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_client_with_limit" e senha "mobile_bff_password_SaqueRapido"
    E navego ate a home de emprestimos
    E clico no botao Simular
    E informo no input o valor R$ "50,00" na tela Valor do Saque
    E avanco no fluxo de Simulacao do Saque
    E avanco no fluxo escolha das parcelas

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Validar direcionamento do botao Avancar
    Quando estou na tela Resultado da Simulacao
    E clico Avancar
    Entao valido que a Tela Condicoes do Saque foi carregada com sucesso

# CENARIO ESTÁ COM BUG NO ANDROID
#  @and02 @ios01 @smokeandroid @smokeios
#  Cenario: [SAQUE_RAPIDO] - Validar fluxo de Cancelamento de Simulacao de Saque
#    Quando estou na tela Resultado da Simulacao
#    E clico em cancelar
#    E clico em Sim
#    Entao a home de emprestimos e apresentada

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Negar Cancelamento de Simulacao
    Quando estou na tela Resultado da Simulacao
    E clico em cancelar
    E clico em Nao
    Entao valido que permanco na tela Resultado da Simulacao

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Validar exibicao da bottoom sheet Cancelamento de Simulacao de Saque
    Quando estou na tela Resultado da Simulacao
    E clico em cancelar
    Entao valido que e exibida uma bottom sheet com o texto "Você tem certeza que gostaria de cancelar a simulação?"