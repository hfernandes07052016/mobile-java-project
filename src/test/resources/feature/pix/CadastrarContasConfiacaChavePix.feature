#language: pt


Funcionalidade: [PIX] - Meus Limites - Cadastrar Contas de Confianca usando "Chave Pix"
  Como: Cliente
  Quero Cadastrar Grupo de Contas de Confianca com limites transacionais diferenciados, de mesma titularidade ou de titularidade diferente para cada conta, por meio de chave Pix.
  Para: Ter a possibilidade de transacionar valores maiores para contas seguras a qualquer momento.

  Contexto: Logar - Acesso o Orbi com um usuario e visualiza a funcionalidade de transferencia pix
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_pix_transactions_5" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo ser direcionado para a funcionalidade meus limites
    E devo ver as mensagens sobre limites
    E o cliente seleciona a opcao Contatos de Confianca


  @and01 @pix @smokeandroid @integrationandroid
  Cenário: [Pix] - Cadastrar contas de confianca por meio de chave Pix
    E o cliente seleciona a opcao Adicionar
    E o cliente escolhe a opcao Chave Pix
    E clico na opcao selecionar tipo de chave
    E selecionar o tipo "CELULAR"
    Quando Preencho o campo com a chave "53998774564"
    Então o cliente cadastrar a chave sem registrar
