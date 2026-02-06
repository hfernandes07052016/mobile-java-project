#language: pt

@account @accountIncome
Funcionalidade: [ACCOUNT] - Emitir informe de rendimentos
  Como: usuario do app Orbi
  Quero: visualizar o informe de rendimentos da minha conta de pagamento.
  Para: utilizar o informe na minha declaracao de IRPF.

  Contexto: Logar - Acesso a tela de boas vindas do app Orbi
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas

  @and02 @ios02 @integrationandroid @integrationios
  Esquema do Cenario: [Account] – Emitir informe de rendimentos <ano>
    Dado que estou logado no app Orbi com usuario "username_account_with_income_report" e senha "password_account" e estou na tela Conta
    E que clico no atalho do carrossel "Minha conta" na tela "Conta"
    Quando clico no botao de informe de rendimentos
    E seleciono o ano base "<ano>"
    E clico no botao de Consultar
    Entao valido que estou na tela "Comprovante"
    E valido os dados do informe de rendimento: "<name>", "<cpf>", "<agencia>", "<conta>", "<ano>"

    Exemplos:
      | ano  | name                    | cpf            | agencia | conta       |
      | 2022 | Renata dos Santos Silva | 354.754.665-64 | 0001    | 059055476-9 |
      | 2021 | Renata dos Santos Silva | 354.754.665-64 | 0001    | 059055476-9 |

  @and02 @ios02 @smokeandroid @smokeios
  Cenario: [Account] – Emitir informe de rendimentos sem movimentacoes
    Dado que estou logado no app Orbi com usuario "username_account_without_transactions" e senha "password_account" e estou na tela Conta
    E que clico no atalho do carrossel "Minha conta" na tela "Conta"
    Quando clico no botao de informe de rendimentos
    Entao valido a mensagem "MESSAGE_MISSING_REPORT"