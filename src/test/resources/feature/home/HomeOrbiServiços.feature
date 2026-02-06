# language: pt

@orbi_servicos @home
Funcionalidade: [HOME] - Validar Orbi servicos na home
  Como cliente Orbi
  Quero acessar o serviços ofertados na home
  Para ter acesso aos beneficios e parcerias

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    E que me autentico no app Orbi utilizando o usuario "99378880690"
    E insiro a senha "010203" e clico em logar

  @and02 @ios07 @smokeandroid @smokeios
  Cenário: [Home] - Validar Orbi servicos na home - Veloe
    Dado visualizo o menu Orbi serviços
    Quando clico no botao Veloe
    Entao valido o texto da veloe "Veloe"

  @and02 @ios07 @smokeandroid @smokeios
  Cenário: [Home] - Validar Orbi servicos na home - Orbi Bank Shopping
    Dado visualizo o menu Orbi serviços
    Quando clico no botao Orbi Bank Shopping
    Entao valido o texto do Orbi Shopping "Orbi Shopping"

