# language: pt

@beneficios @554532
Funcionalidade: [BENEFICIOS] - Acessar o Cashback da Conta
  Como: Renata
  Quero: Acessar opcao de cashback da conta
  Para: Permitir que visualize as informacoes de cashback caso tenha

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas

  @and02 @smokeandroid
  Cenario: [Beneficios] - Validar se os elementos da tela de cashback da conta sao exibidos
    Quando que me autentico no app Orbi utilizando o usuario "15649025010"
    E insiro a senha "010203" e clico em logar
    Entao valido mensagem de boas vindas na home
    Quando clico no botao do menu Beneficios
    E clico no botao para fechar o carrossel de boas vindas
    E clico no botao Ver cashback
    Entao valido que as informacoes de cashback da conta sao exibidas

  @and02 @smokeandroid
  Cenario: [Beneficios] - Consultar lista de cashbacks pendentes
    Quando que me autentico no app Orbi utilizando o usuario "41880514001"
    E insiro a senha "010203" e clico em logar
    Entao valido mensagem de boas vindas na home
    Quando clico no botao do menu Beneficios
    E clico no botao para fechar o carrossel de boas vindas
    E clico no botao Ver cashback
    E clico no botao ver todos
    Entao valido que os cashbacks pendentes sao exibidos

  @and02 @smokeandroid
  Cenario: [Beneficios] - Consultar Extrato de cashback
    Quando que me autentico no app Orbi utilizando o usuario "15649025010"
    E insiro a senha "010203" e clico em logar
    Entao valido mensagem de boas vindas na home
    Quando clico no botao do menu Beneficios
    E clico no botao para fechar o carrossel de boas vindas
    E clico no botao Ver cashback
    E clico no extrato de cashbacks
    Entao valido que o extrato e exibido
