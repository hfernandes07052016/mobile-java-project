# language: pt

@saquerapido @quickwithdrawalvalue

Funcionalidade: [SAQUE_RAPIDO] - Validar Tela Valor do Saque

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_client_with_limit" e senha "mobile_bff_password_SaqueRapido"
    E navego ate a home de emprestimos
    E clico no botao Simular
    E estou na tela escolha do Valor do Saque

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [Saque_Rapido] - Validar fluxo de escolha de Valor do Saque
    Quando informo no input o valor R$ "60,00"
    E avanco no fluxo de Simulacao
    Entao valido que a tela de escolha das parcelas foi carregada com sucesso

  @and02 @ios01 @smokeandroid @smokeios
  Esquema do Cenario: [Saque_Rapido] - Validar escolha de valor <cenario> de saque
   Quando informo no input o valor R$ "<valor>"
   Entao valido que o botao avancar permanece "<status>"

  Exemplos:
  | cenario  | valor  | status       |
  | invalido | 20,00  | desabilitado |
  | valido   | 60,00  | habilitado   |




