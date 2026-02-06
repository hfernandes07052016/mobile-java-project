#language: pt

@account @accountFaq
Funcionalidade: [ACCOUNT] - Acessar a FAQ pelo menu Conta
  Como: Renata
  Quero: Acessar a FAQ dos produtos ofertados pelo menu Conta
  Para: tirar minhas duvidas sobre os produtos

  Contexto: Logar - Acesso o Orbi com um usuario valido e acesso menu Conta
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "username_account_balance" e senha "password_account" e estou na tela Conta

  @and02 @ios01 @smokeandroid @smokeios
  Cenario: [Account] – Validar acesso a FAQ Assistente Virtual atraves da Home da Conta
    Quando clico no botao Ajuda na Home da Conta
    E valido que estou na tela "Ajuda"
    Quando clico no botao Abrir assistente virtual na Ajuda da Conta
    Entao a cliente e direcionada para a tela de atendimento

  @and01 @ios02 @smokeandroid @smokeios
  Cenario: [Account] – Validar o fluxo de voltar para a Home da Conta apos acessar a FAQ
    Quando clico no botao Ajuda na Home da Conta
    E valido que estou na tela "Ajuda"
    E clico no botao Abrir assistente virtual na Ajuda da Conta
    Entao a cliente e direcionada para a tela de atendimento
    Quando clico em voltar na tela Assistente Virtual
    E clico em voltar na tela Ajuda da Home da Conta
    Entao valido que estou na tela "Conta"