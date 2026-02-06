#language: pt

@account @accountTransactions
Funcionalidade: [ACCOUNT] - Emitir movimentacoes de conta
  Como: Renata
  Quero: transferir um valor para a conta de uma pessoa tambem titular da conta de pagamento
  Para: repassar o valor que devo a costureira que realizou um servico para mim

  Contexto: Logar - Acesso o Orbi com um usuario valido e acesso menu Conta
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "username_account_balance" e senha "password_account" e estou na tela Conta

  @and01 @ios03 @integrationandroid @integrationios
  Esquema do Cenario: [Account] – Filtrar movimentacao para ultimos <days> dias
    Quando clico no atalho do carrossel "Movimentações" na tela "Conta"
    Entao a cliente e direcionada para a tela de "Movimentações"
    Quando clico no botao de filtrar movimentacoes
    E seleciono opcao de periodo dos ultimos "<days>" dias
    E aplico o filtro selecionado
    Entao devera retornar a lista de transacoes do periodo selecionado

    Exemplos:
      | days |
      | 15   |
      | 30   |
      | 60   |

  @and02 @ios03 @integrationandroid @integrationios
  Esquema do Cenario: [Account] – Filtrar movimentacao entre o periodo de <startDate> a <endDate>
    Quando clico no atalho do carrossel "Movimentações" na tela "Conta"
    Entao a cliente e direcionada para a tela de "Movimentações"
    Quando clico no botao de filtrar movimentacoes
    E seleciono opcao de periodo personalizada
    E clico para informar a data de inicio
    E seleciono a data "<startDate>"
    E clico para informar a data de fim
    E seleciono a data "<endDate>"
    E aplico o filtro selecionado
    Entao devera retornar a lista de transacoes do periodo selecionado

    Exemplos:
      | startDate  | endDate    |
      | 01/10/2020 | 01/11/2020 |
      | 01/10/2020 | 01/11/2021 |

  @and02 @ios1 @smokeandroid @smokeios
  Cenario: [Account] – Validar informacao de saldo na tela de movimentacoes
    Quando clico no atalho do carrossel "Movimentações" na tela "Conta"
    Entao a cliente e direcionada para a tela de "Movimentações"
    E valido que o saldo da conta e mostrado na tela