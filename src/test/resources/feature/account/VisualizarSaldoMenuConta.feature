#language: pt

@account @accountBalance
Funcionalidade: [ACCOUNT] - Visualizar saldo e valores de remuneracao da conta
  Como: usuario do app Orbi
  Quero: consultar saldo da conta e valores de rendimento do mes corrente.
  Para: usar melhor meu dinheiro, deixando render e utilizando o recurso no momento que desejar.

  Contexto: Acesso a tela de boas vindas do app Orbi
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E estou logado no app com usuario "username_account_balance" e senha "password_account" e estou no menu Conta

  @and02 @ios02 @smokeandroid @smokeios
  Cenario: [Account] – Validar se o saldo da conta esta sendo apresentado no menu Conta
    Quando visualizo o saldo no menu Conta
    Entao valido que o saldo em conta na home da Conta e de "81.00" reais
    E valido o texto "SALDO EM CONTA" para saldo na home da Conta

#  @and02 @ios02 @integrationandroid @integrationios - Esta caindo no cenario de erro - dock retornando 404
#  Cenario: [Account] – Validar se o total de rendimentos do mes esta sendo apresentado no menu Conta
#    Quando visualizo o saldo no menu Conta
#    Entao valido que a remuracao do mes corrente esta sendo apresentada no menu Conta
#    E valido o texto "RENDEU ESTE MÊS" para remuneracao na home da Conta