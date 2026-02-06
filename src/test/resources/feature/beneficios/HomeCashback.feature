#language: pt

@beneficios @591164
Funcionalidade: [BENEFICIOS] - Acessar area de Beneficios do Orbi
  Como: Renata
  Quero: Acessar a home de beneficios
  Para: Permitir que navegue pela area de Beneficios do app Orbi

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app

  @and02 @ios07 @smokeandroid @smokeios
  Cenario: [Beneficios] - Acessar o Orbi Bank Shop pelo menu da home de beneficios
    E que me autentico no app Orbi utilizando o usuario "77124833531"
    E insiro a senha "122356" e clico em logar
    Entao valido mensagem de boas vindas na home
    Quando clico no botao do menu Beneficios
    E clico no botao para fechar o carrossel de boas vindas
    E clico no botao para fechar o modal
    E clico no menu do Orbi Bank Shop
    Entao verifico que a tela do Orbi Bank Shop foi exibida

  @and02 @ios07 @smokeandroid @smokeios
  Cenario: [Beneficios] - Acessar o Orbi Bank Shop pelo botão Ver Tudo da home de beneficios
    E que me autentico no app Orbi utilizando o usuario "77124833531"
    E insiro a senha "122356" e clico em logar
    Entao valido mensagem de boas vindas na home
    Quando clico no botao do menu Beneficios
    E clico no botao para fechar o carrossel de boas vindas
    E clico no botao para fechar o modal
    E clico no botao Ver Tudo do Orbi Bank Shop
    Entao verifico que a tela do Orbi Bank Shop foi exibida

 @and02 @ios07 @smokeandroid @smokeios
 Cenario: [Beneficios] - Acessar o Orbi Bank Shop pelo banner da home de beneficios
   E que me autentico no app Orbi utilizando o usuario "77124833531"
   E insiro a senha "122356" e clico em logar
   Entao valido mensagem de boas vindas na home
   Quando clico no botao do menu Beneficios
   E clico no botao para fechar o carrossel de boas vindas
   E clico no botao para fechar o modal
   E clico no banner do Orbi Bank Shop
   Entao verifico que a tela do Orbi Bank Shop foi exibida

  @and02 @ios07 @smokeandroid @smokeios
  Cenario: [Beneficios] - Visualizar valores pendentes no cashback da conta
    E que me autentico no app Orbi utilizando o usuario "77124833531"
    E insiro a senha "122356" e clico em logar
    Entao valido mensagem de boas vindas na home
    Quando clico no botao do menu Beneficios
    E clico no botao para fechar o carrossel de boas vindas
    E clico no botao para fechar o modal
    E clico no botao Ver cashback
    Entao valido que estou na tela de cashback da conta

  @and02 @ios07 @smokeandroid
  Cenario: [Beneficios] - Cliente que ainda nao possui cashback
    E que me autentico no app Orbi utilizando o usuario "41880514001"
    E insiro a senha "010203" e clico em logar
    Entao valido mensagem de boas vindas na home
    Quando clico no botao do menu Beneficios
    E clico no botao para fechar o carrossel de boas vindas
    E visualizo a mensagem que ainda nao possuo cashback
    Entao clico no botao Quero entender melhor
