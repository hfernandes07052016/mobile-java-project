#language: pt

Funcionalidade: [PIX] Gestao das chaves Pix
  Como: Renata
  Quero: gerir as chaves pix associadas a conta digital
  Para: realizar movimentacoes financeiras baseadas no pix

  Contexto: Logar - Acesso o Orbi com um usuario ativo
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app


  @and02 @ios07 @pix @BS555770 @smokeandroid @integrationandroid @smokeios @BS566624
  Esquema do Cenario: [PIX] - Cadastrar uma chave Pix do tipo CPF
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_1" e senha "password_pix" sendo primeiro acesso ao Pix
    E devo visualizar os tipos de chaves
    Quando seleciono o tipo "<TIPO DE CHAVE>"
    E clico no botao Estou ciente quero avancar
    Entao devo ver a mensagem "<MENSAGEM>"

    Exemplos:
      | TIPO DE CHAVE   | MENSAGEM                      |
      | CPF             | Chave cadastrada com sucesso! |


  @and02 @pix @BS555770 @smokeandroid @integrationandroid
  Esquema do Cenario: [PIX] - Cadastrar uma chave Pix do tipo Aleatoria
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_2" e senha "password_pix" sendo primeiro acesso ao Pix
    E devo visualizar os tipos de chaves
    E devo validar o titulo de cadastro
    Quando seleciono o tipo "<TIPO DE CHAVE>"
    E clico no botao Estou ciente quero avancar
    Entao devo ver a mensagem "<MENSAGEM>"

    Exemplos:
      | TIPO DE CHAVE   | MENSAGEM                      |
      | Chave Aleatória | Chave cadastrada com sucesso! |


  @and02 @pix @BS555770 @smokeandroid @integrationandroid
  Esquema do Cenario: [PIX] - Cadastrar uma chave Pix do tipo Celular e Email com sucesso
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_2" e senha "password_pix" sendo primeiro acesso ao Pix
    E devo visualizar os tipos de chaves
    E devo visualizar o campo "<TIPO DE CHAVE>"
    Quando preencho o campo "<TIPO DE CHAVE>" com a chave PIX "<CHAVE PIX>"
    Entao devo recuperar o token do cliente com "<TIPO DE CHAVE>"
    E devo ver a mensagem "<MENSAGEM>"

    Exemplos:
      | TIPO DE CHAVE | CHAVE PIX               | MENSAGEM                      |
      | Celular       | 63979743963             | Chave cadastrada com sucesso! |
      | E-mail        | cobag67222@tipent.com   | Chave cadastrada com sucesso! |