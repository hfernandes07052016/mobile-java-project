#language: pt

@account @accountData
Funcionalidade: [ACCOUNT] - Visualizar e compartilhar os dados da conta
  Como: usuario do app Orbi
  Quero: ver os dados da minha conta de forma facil, rapida e resumida
  Para: poder visualizar os dados da conta e compartilhar essas informacoes

  Contexto: Logar - Acesso o Orbi com um usuario valido e acesso menu Conta
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "username_account_balance" e senha "password_account" e estou na tela Conta

  @and02 @ios02 @smokeandroid @smokeios
  Cenario: [Account] – Validar informacao dos dados da conta do usuario e compartilhar esses dados
    Quando clico no atalho do carrossel "Minha conta" na tela "Conta"
    Entao valido que estou na tela "Minha conta"
    E valido que constam os dados de usuario em Minha Conta do menu Conta
    E verifico que e possivel Compartilhar dados da conta