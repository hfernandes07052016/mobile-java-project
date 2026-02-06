# language: pt

@home
Funcionalidade: [HOME] - Consultar Home do Orbi
  Como: Renata
  Quero: Consultar o saldo da conta, o cartao e os anuncios da home
  Para: Permitir que navegue na home do Orbi

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado que e gerado uma cliente MC na Conductor
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    E que me autentico no app Orbi utilizando o usuario criado
    E insiro a senha e clico em logar

#  @ios01 @and04 @smokeandroid @smokeios @bs130562 @bs140051 @bs222547
#  Cenario: [Home] - Validar navegacao do usuario na home e efetuar logoff
#    Quando estou na tela de Home do Orbi
#    E valido o componente de cartoes na Home
#    E visualizo o saldo "R$ 0,00" do usuario na Home
#    E valido o final do cartao "Final 7078" na Home
#    E realizo o swipe para baixo da home
#    E valido o anuncio "Sua Conta digital" com texto "Aqui você tem facilidade para pagar contas, receber e transferir dinheiro. Orbi é a conta digital que faz seu mundo girar. 🪐✨"
#    E valido o anuncio "Do seu jeito" com texto "Não tem mistério. Com apenas alguns cliques é possível realizar transações com autonomia e segurança. 😉"
#    E realizo o swipe no componente de anuncios da home
#    E valido o anuncio "Meu Cartão" com texto "Praticidade nas compras do dia a dia em nossas lojas, no app Renner ou onde você quiser. 🤩"
#    E clico no botao Perfil do Usuario na Home
#    E estou na tela de Meu Orbi da Home
#    Quando clico no botao Sair do App
#    Entao confirmo o logout do Orbi a mensagem "Você sempre poderá entrar novamente."
#    E que estou na tela de login do orbi deslogada

#  @ios03 @and02 @smokeandroid @smokeios @259877
#  Cenario: [Home] - Validar componente de Anuncios da Home
#    Quando estou na tela de Home do Orbi
#    E realizo o swipe para baixo da home
#    Entao valido o anuncio "Sua Conta digital" com texto "Aqui você tem facilidade para pagar contas, receber e transferir dinheiro. Orbi é a conta digital que faz seu mundo girar. 🪐✨"
#    E valido o anuncio "Do seu jeito" com texto "Não tem mistério. Com apenas alguns cliques é possível realizar transações com autonomia e segurança. 😉"
#    Entao realizo o swipe no componente de anuncios da home
#    E valido o anuncio "Meu Cartão" com texto "Praticidade nas compras do dia a dia em nossas lojas, no app Renner ou onde você quiser. 🤩"

  @ios01 @and02 @smokeandroid @smokeios
  Cenario: [Home] - Validar componente de Cartoes da Home
    Quando estou na tela de Home do Orbi
    Entao valido o componente de cartoes na Home
    E valido que tem um valor de limite disponivel no cartao na Home
    E valido que tem um valor de fatura aberta no cartao na Home
    E valido o final do cartao "Final 9031" na Home

  @and02 @ios01 @integrationandroid
  Cenario: [Home] - Validar componente de atalhos na home
    Quando estou na tela de Home do Orbi
    Entao valido o componente de atalhos na home
    E valido o atalho "Pagar conta" na home
    E valido o atalho "Transferir" na home
    E valido o atalho "Depositar" na home
    E valido o atalho "Meus limites" na home
    E valido o atalho "Movimentações" na home

  @and02 @ios01 @integrationandroid @pbi586163
  Cenario: [Home] - Validar tela de edicao de atalhos da home
    Quando estou na tela de Home do Orbi
    Entao valido o componente de atalhos na home
    E clico no atalho do carrossel "Editar atalhos" na tela "home"
    E valido a tela de edicao de atalho da home
    E valido a mensagem "HOME_SCREEN_SHORTCUT_MESSAGE"
    Entao verifico se pix e o primeiro atalho
    E tento mover segundo atalho para primeira posicao
    E verifico se pix e o primeiro atalho na home


#  -----------Mais ações mapeadas:
#   Entao clico no botao Ajuda na Home
#   Entao clico no botao do menu Home
#   Entao clico no botao do menu Cartoes
#   Entao clico no botao do menu Conta
