#language: pt

@beneficios
Funcionalidade: [BENEFICIOS] - Acessar area de Beneficios do Orbi
  Como: Renata
  Quero: Acessar a home de beneficios
  Para: Permitir que navegue pela area de Beneficios do app Orbi

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas

  @and02 @smokeandroid
  Cenario: [Beneficios] - Acessar area Veloe
    E que me autentico no app Orbi utilizando o usuario "15649025010"
    E insiro a senha "010203" e clico em logar
    Entao valido mensagem de boas vindas na home
    Quando clico no botao do menu Beneficios
    E clico no botao para fechar o carrossel de boas vindas
    Entao clico no banner Veloe

  @and02 @smokeandroid
  Cenario: [Beneficios] - Acessar area de veloe para cliente que solicitou cadastro
    E que me autentico no app Orbi utilizando o usuario "41880514001"
    E insiro a senha "010203" e clico em logar
    Entao valido mensagem de boas vindas na home
    Quando clico no botao do menu Beneficios
    E clico no botao para fechar o carrossel de boas vindas
    E clico no banner Veloe
    E verifico que a mensagem de solicitacao enviada e exibida
    Entao clico no botao do site da Veloe e sou redirecionado para a pagina principal

