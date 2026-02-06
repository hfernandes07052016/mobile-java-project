#language: pt


Funcionalidade: [PIX] - Transferencia por dados bancarios
  Como: Cliente
  Quero: Efetuar a transferencia Pix atraves de digitacao de dados bancarios do recebedor
  Para: Realizar movimentacoes dentro do ecossistema Pix sem necessidade de uma chave Pix

  Contexto: Logar - Acesso o Orbi com um usuario e visualiza a funcionalidade de transferencia pix
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_pix_transactions_5" e senha "password_pix" e estou na tela Pix
    E eu acessar transferir

  @and02 @ios07 @pix @smokeandroid @BS540313 @integrationandroid @smokeios
  Cenario: [PIX] - Validar informacoes no comprovante de transferencia manual
    E acessar nao tenho a chave do destinatario
    E o app solicita que informe o banco
    E informar o banco valido
    E deve exibir os dados do banco para confirmacao
    E confirmo o banco que desejo
    E o app solicita que preencha os demais dados da conta
    E preencher os campos com dados validos
    E o botao continuar habilitado
    E o botao continuar foi acionado
    E Preencho o campo com o valor "5222"
    E clico no botao continuar
    E devo validar titulo "Confirme os dados da transferência"
    E Preencho o campo com a descricao "teste"
    Quando eu confirmar a transferencia
    Entao devo validar titulo "Prontinho! Sua transferência foi enviada"
    E clico no botao Ver Comprovante
    E valido as informacoes no comprovante de transferencia por dados manual