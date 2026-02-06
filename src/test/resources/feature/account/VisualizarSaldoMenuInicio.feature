#language: pt

@account @accountBalance
Funcionalidade: [ACCOUNT] - Visualizar saldo e valores de remuneracao na Home do app
  Como: usuario do app Orbi
  Quero: consultar saldo da conta e valores de rendimento do mes corrente.
  Para: usar melhor meu dinheiro, deixando render e utilizando o recurso no momento que desejar.

  Contexto: Acesso a tela de boas vindas do app Orbi
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E estou logado no app com usuario "username_account_balance" e senha "password_account" e estou na tela Home

  @and02 @ios02 @smokeandroid @smokeios
  Cenario: [Account] – Validar se o saldo da conta esta sendo apresentado na Home do app
    Quando visualizo o saldo em conta na Home do app
    Entao valido que o saldo em conta na Home e de "81.00" reais
    E valido o texto "SALDO EM CONTA" para saldo na home do app

  @and02 @ios02 @integrationandroid @integrationios
  Cenario: [Account] – Validar se a opcao Ver extrato na Home do app redireciona o usuario para movimentacoes
    Quando clico na opcao Ver extrato na Home do app
    Entao valido que estou na tela "Movimentações"

#  @and02 @ios02 @integrationandroid @integrationios - Esta caindo no cenario de erro - dock retornando 404
#  Cenario: [Account] – Validar se o total de rendimentos do mes esta sendo apresentado na Home do app
#    Quando visualizo o saldo em conta na Home do app
#    Entao valido que a remuracao do mes corrente esta sendo apresentada na Home do app
#    E valido o texto "RENDEU ESTE MÊS" para remuneracao na home do app