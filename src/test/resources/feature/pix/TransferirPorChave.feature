#language: pt


Funcionalidade: [PIX] Transferir por chave Pix
  Como: Um usuario
  Quero: Transferir dinheiro para outra pessoa utilizando a chave Pix
  Para: Facilitar o processo de envio de dinheiro de forma rapida e segura

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_pix_transactions_5" e senha "password_pix" e estou na tela Pix
    E eu acessar transferir


  @and01 @ios07 @pix @transferirPorChave @smokeandroid @integrationandroid @smokeios @BS550938
  Esquema do Cenario: [PIX] - Validar informacoes no comprovante de transferencia Pix
    E devo validar titulo "Para qual chave Pix você deseja transferir?"
    E clico na opcao selecionar tipo de chave
    E selecionar o tipo "<TIPO DE CHAVE>"
    E Preencho o campo com a chave "<CHAVES>"
    E clico no botao transferir para esta chave
    E Preencho o campo com o valor "5222"
    E clico no botao continuar transacao pix por chave
    E devo validar titulo "Confirme os dados da transferência"
    Quando eu confirmar a transferencia por chave pix
    Entao devo validar titulo "Prontinho! Sua transferência foi enviada"
    E clico no botao Ver Comprovante
    E valido as informacoes no comprovante de transferencia por chave pix

    Exemplos:
      | TIPO DE CHAVE | CHAVES      |
      | CPF           | 43276122006 |
      | EMAIL         | testeautochave98@gmail.com |
      | EVP           | c0bbab01-fa75-49d1-add9-cde28979ce95 |
      | CELULAR       | 53997655434 |