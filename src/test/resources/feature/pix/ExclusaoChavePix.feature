#language: pt

Funcionalidade: [PIX] - Excluir chave pix
  Como: Renata
  Quero: Excluir as chaves pix associadas a conta digital
  Para: realizar movimentacoes financeiras baseadas no pix

  Contexto: Logar - Acesso o Orbi com um usuario ativo
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app


  @and02 @ios07 @pix @BS537812 @smokeandroid @integrationandroid @smokeios @BS566624
  Cenario: [Pix] - Verificar mensagem de sucesso apos excluir chave CPF
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_1" e senha "password_pix" sendo primeiro acesso ao Pix
    E avanco na modal de aviso sobre Pix
    E devo visualizar a chave a ser excluida
    Quando excluir a chave
    Entao verifica mensagem Chave excluida com sucesso


  @and02 @pix @BS537812 @smokeandroid @integrationandroid
  Cenario: [Pix] - Verificar proxima chave a ser excluida apos excluir chave aleatoria
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_2" e senha "password_pix" sendo primeiro acesso ao Pix
    E avanco na modal de aviso sobre Pix
    E devo visualizar a chave a ser excluida
    Quando excluir a chave
    Entao devo visualizar a proxima chave a ser excluida


  @and02 @pix @BS537812 @smokeandroid @integrationandroid
  Cenario: [Pix] - Verificar proxima chave a ser excluida apos excluir chave Celular
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_2" e senha "password_pix" sendo primeiro acesso ao Pix
    E avanco na modal de aviso sobre Pix
    E devo visualizar a chave a ser excluida
    Quando excluir a chave
    Entao devo visualizar a proxima chave a ser excluida


  @and02 @pix @BS537812 @smokeandroid @integrationandroid
  Cenario: [Pix] - Verificar mensagem de sucesso apos excluir chave Email
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_2" e senha "password_pix" sendo primeiro acesso ao Pix
    E avanco na modal de aviso sobre Pix
    E devo visualizar a chave a ser excluida
    Quando excluir a chave
    Entao verifica mensagem Chave excluida com sucesso