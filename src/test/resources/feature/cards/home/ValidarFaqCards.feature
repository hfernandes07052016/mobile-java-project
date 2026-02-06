# language: pt

@homecards
Funcionalidade: [CARDS] - Validar Tela da FAQ de Cards

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home

  @and02 @ios02 # @smokeandroid @smokeios - Ajustar pois está com erro
  Cenario: [Cards] - Validar Tela FAQ Cards
    E clico no botao Ajuda na Home
    Entao estou na tela de Ajuda da Home
    E valido o texto da lista de ajuda "O que é o cartão virtual Orbi?" e apresantado em tela
    E valido o texto da lista de ajuda "Qual a diferença do cartão virtual Orbi e cartão virtual MC?" e apresantado em tela
    Quando clico no texto da lista de ajuda "O que é o cartão virtual Orbi?"
    Entao estou na tela de Ajuda com titulo "O que é o cartão virtual Orbi?" com a imagem e com o texto "É um cartão confiável e prático para uso exclusivo em transações em sites de compras, aplicativos e serviços on-line diversos."
    Quando retorno para a tela anterior em Ajuda
    Entao estou na tela de Ajuda da Home
    Quando clico no texto da lista de ajuda "Qual a diferença do cartão virtual Orbi e cartão virtual MC?"
    Entao estou na tela de Ajuda com titulo "Qual a diferença do cartão virtual Orbi e cartão virtual MC?" com a imagem e com o texto "O cartão virtual Orbi utiliza o saldo disponível na conta Orbi. Já o cartão virtual Meu Cartão utiliza o limite de crédito do Meu Cartão."
