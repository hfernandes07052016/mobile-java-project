#language: pt

Funcionalidade: [PIX] - Listagem das chaves Pix
  Como: Renata
  Quero: gerir as chaves pix associadas a conta digital
  Para: realizar movimentacoes financeiras baseadas no pix

  Contexto: Logar - Acesso o Orbi com um usuario ativo
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app

  @and02 @pix @smokeandroid @integrationandroid
  Cenario: [Pix] - Listar chaves cadastradas sem nenhuma chave
    E que estou logado no app Orbi com usuario "username_pix_transactions_5" e senha "password_pix" sendo primeiro acesso ao Pix
    Quando acessar a tela principal do PIX
    Entao nenhuma chave e exibida

  @and02 @pix @smokeandroid @integrationandroid
  Cenario: [Pix] - Exibe chave Pix CPF na lista
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_3" e senha "password_pix" sendo primeiro acesso ao Pix
    E avanco na modal de aviso sobre Pix
    E clico no botao Ok!Entendido
    Entao a chave "CPF" e exibida


