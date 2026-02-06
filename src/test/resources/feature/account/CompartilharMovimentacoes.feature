#language: pt

@account @accountShareTransactions
Funcionalidade: [ACCOUNT] - Compartilhamento de movimentacao da conta de pagamento
  Como: Renata
  Quero: ter como compartilhar a relacao contendo as minhas movimentacoes na conta Orbi
  Para: conferir as minhas movimentacoes na conta de outra forma e repassar estas movimentacoes para mim ou outra pessoa

  Contexto: Logar - Acesso o Orbi com um usuario valido e acesso menu Conta
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "username_account_balance" e senha "password_account" e estou na tela Conta
    E clico no atalho do carrossel "Movimentações" na tela "Conta"
    E a cliente e direcionada para a tela de "Movimentações"

  @and01 @ios02 @integrationandroid @integrationios
  Esquema do Cenario: [Account] – Compartilhar movimentacao dos ultimos <days> dias
    Quando clico no botao de Compartilhar movimentacoes
    E seleciono opcao de periodo dos ultimos "<days>" dias
    E clico no botao Baixar na tela Compartilhar movimentacoes
    Entao verifico se o arquivo pdf foi gerado para a conta "number_account_balance"

    Exemplos:
      | days |
      | 15   |
      | 30   |
      | 60   |

  @and02 @ios02 @smokeandroid @smokeios
  Esquema do Cenario: [Account] – Compartilhar movimentacao entre o periodo de <startDate> a <endDate>
    Quando clico no botao de Compartilhar movimentacoes
    E seleciono opcao de periodo personalizada
    E clico para informar a data de inicio
    E seleciono a data "<startDate>"
    E clico para informar a data de fim
    E seleciono a data "<endDate>"
    E clico no botao Baixar na tela Compartilhar movimentacoes
    Entao verifico se o arquivo pdf foi gerado para a conta "number_account_balance"

    Exemplos:
      | startDate  | endDate    |
      | 01/10/2021 | 01/11/2021 |
      | 01/11/2021 | 01/12/2021 |