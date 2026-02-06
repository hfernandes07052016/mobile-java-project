#language: pt


Funcionalidade: [PIX] Reivindicar Chave Pix
  Como: Um usuario
  Quero: Realizar um processo de reivindicação de chave PIX
  Para: Ser o dono da chave reivindicada

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_pix_claim_requester" e senha "password_pix" e estou na tela Pix


  @and01 @ios07 @pix @smokeandroid @integrationandroid @smokeios @BS588702
  Cenario: [PIX] - Exibir botãa de reivindicar chave ao cadastra chave ativa em outra conta Orbi
    E cadastro uma chave pix email pela API para o doador
    E acessar a opcao minhas chaves
    E clico para registrar uma nova chave
    E devo selecionar a chave a ser reivindicada "E-mail"
    E preencho o campo "E-mail" com a chave PIX "pix_donator_email_key"
    Quando devo recuperar o token do cliente com "E-mail" e "pix_donator_email_key"
    Entao verifico o botao de reivindicacao


