# language: pt

@configcards
Funcionalidade: [CARDS] - Alterar Data Vencimento da Fatura

Contexto: Logar - Acesso o Orbi com um usuario
  Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
  E que possuo conta e passo pela tela de boas vindas
  Quando que e gerado uma cliente MC na Conductor
  E cadastro a cliente na WhiteList
  E gero um novo device Id
  E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
  E que me autentico no app Orbi utilizando o usuario criado
  E insiro a senha "687017" e clico em logar
  Quando clico no botao do menu Cartoes
  Entao estou na tela de Home de Cartoes
  Quando clico no botao "Configurações" do carrossel na tela "Cartões"
  Entao valido que estou na tela de configuracoes do cartao orbi bank

  @and02 @ios07 @smokeandroid @smokeios @task-545861
  Cenario: [Cards] - Validar Alteracao Data Vencimento da Fatura
    E valido que a opcao "Vencimento da fatura" esta visivel na tela de configuracao do cartao orbi bank
    E valido que a data de vencimento da fatura esta sendo mostrada na tela de configuracao do cartao
    Quando clico na opcao "Vencimento da fatura" na tela de configuracao do Cartao Orbi Bank
    Entao valido que estou na tela de configuracao para alterar a data de vencimento da fatura
    Quando clico para selecionar a nova data de vencimento
    E seleciono o dia "10"
    Entao valido que o dia "10" foi selecionado com sucesso
    Quando clico no botao Alterar Vencimento para alterar data de vencimento
    E confirmo a alteracao da data de vencimento da fatura
    Entao valido que a tela de sucesso na alteracao da data de vencimento foi carregada com sucesso
    Quando clico em OK, entendi na tela de sucesso da alteracao da data de vencimento
    Entao valido que o dia "10" esta sendo mostrado na tela de configuracao conforme alterado

