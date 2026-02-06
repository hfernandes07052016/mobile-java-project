# language: pt

@home
Funcionalidade: [HOME] - Consultar tela de Ajuda do Orbi
  Como: Renata
  Quero: Acessar os textos de ajuda e abrir o chat para atendimento
  Para: tirar minhas dúvidas sobre o Orbi

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    E que me autentico no app Orbi utilizando o usuario "99378880690"
    E insiro a senha "010203" e clico em logar

  @and02 @ios02 @smokeandroid @smokeios
  Cenario: [Home] - Validar link de acesso a conteudo na tela de ajuda
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    Quando clico a opcao "Ajuda" na lista da Minha Conta da Home
    Entao valido o primeiro titulo da lista de ajuda "O que é Orbi Bank?" e apresentado em tela
    E valido o segundo titulo da lista de ajuda "Como fazer um Pix?" e apresentado em tela
    E valido o terceiro titulo da lista de ajuda "Como acessar o cartão virtual do Meu Cartão?" e apresentado em tela
    E valido o quarto titulo da lista de ajuda "O que é cashback?" e apresentado em tela
    E valido o quinto titulo da lista de ajuda "Como utilizar o saldo da conta do Orbi Bank para compras?" e apresentado em tela

  @and02 @ios02 @smokeandroid @smokeios
  Cenario: [Home] - Validar conteudo "O que é Orbi Bank?" em tela de ajuda
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E clico a opcao "Ajuda" na lista da Minha Conta da Home
    Quando clico no primeiro titulo da lista de ajuda
    Entao devo ser redirecionado para a proxima tela e validar o primeiro titulo "O que é Orbi Bank?" e com o texto "Orbi Bank chegou para combinar com você. E está só começando!"

  @and02 @ios02 @smokeandroid @smokeios
  Cenario: [Home] - Validar conteudo "Como fazer um Pix?" em tela de ajuda
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E clico a opcao "Ajuda" na lista da Minha Conta da Home
    Quando clico no segundo titulo da lista de ajuda
    Entao devo ser redirecionado para a proxima tela e validar o segundo titulo "Como fazer um Pix?" e com o texto "Para fazer um Pix basta acessar o item Pix aqui no app da conta do Orbi Bank."

  @and02 @ios02 @smokeandroid @smokeios
  Cenario: [Home] - Validar conteudo "Como acessar o cartao virtual do Meu Cartao?" em tela de ajuda
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E clico a opcao "Ajuda" na lista da Minha Conta da Home
    Quando clico no terceiro titulo da lista de ajuda
    Entao devo ser redirecionado para a proxima tela e validar o terceiro titulo "Como acessar o cartão virtual do Meu Cartão?" e com o texto "Para ativar o cartão virtual do Meu Cartão é só acessar a seção “Cartões” e depois selecionar a imagem do Meu Cartão."

  @and02 @ios02 @smokeandroid @smokeios
  Cenario: [Home] - Validar conteudo "O que é cashback?" em tela de ajuda
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E clico a opcao "Ajuda" na lista da Minha Conta da Home
    Quando clico no quarto titulo da lista de ajuda
    Entao devo ser redirecionado para a proxima tela e validar o quarto titulo "O que é cashback?" e com o texto "O cashback do Orbi Bank é um programa de benefícios criado especialmente para você."

  @and02 @ios03 @smokeandroid @smokeios
  Cenario: [Home] - Validar conteudo "Como utilizar o saldo da conta do Orbi Bank para compras?" em tela de ajuda
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E clico a opcao "Ajuda" na lista da Minha Conta da Home
    Quando clico no quinto titulo da lista de ajuda
    Entao devo ser redirecionado para a proxima tela e validar o quinto titulo "Como utilizar o saldo da conta do Orbi Bank para compras?" e com o texto "Para usar o saldo da sua conta do Orbi Bank em compras ou pagamentos, utilize o Pix como meio de pagamento."

#  -----------Mais ações mapeadas:
#    Quando clico no botao Abrir assistente virtual na Ajuda





