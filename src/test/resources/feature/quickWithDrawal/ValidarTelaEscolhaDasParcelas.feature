# language: pt

@saquerapido @choiceofplots

Funcionalidade: [SAQUE_RAPIDO] - Validar Tela Escolha das parcelas

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_client_with_limit" e senha "mobile_bff_password_SaqueRapido"
    E navego ate a home de emprestimos
    E clico no botao Simular
    E informo no input o valor R$ "100,00" na tela Valor do Saque
    E avanco no fluxo de Simulacao do Saque
    E estou na tela de escolha das parcelas

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Validar fluxo de escolha de parcelas do Saque
    Quando clico em avancar
    E clico em OK, entendi
    Entao valido que a tela Resultado da Simulacao foi carregada com sucesso

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Validar fluxo redirecionar simular novamente
    Quando clico em Simular novamente
    Entao valido que sou direcionado para tela de Valor do Saque

 @and02 @ios01 @smokeandroid @smokeios
  Cenario: [SAQUE_RAPIDO] - Exibir Lista de parcelas
    Quando clico em Selecione o Numero de Parcelas
    Entao valido que e exibido uma lista com opcoes de parcelamento