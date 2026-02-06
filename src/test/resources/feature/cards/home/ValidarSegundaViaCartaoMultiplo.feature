# language: pt

@homecards
Funcionalidade: [CARDS] - Segunda via de Cartao Multiplo OrbiBank - Home de Cards

  @ios01 @and01
  Cenario: [Cards] - Validar Mensagem de Cliente Sem Cartao Disponivel e Nao Solicitou Segunda Via
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_without_cards" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes
    E valido que o usuario nao possui cartoes
    E nao solicitou a segunda via
    E valido que o botao "Configurações" do carrossel nao esta presente na tela

  @ios01 @and01
  Cenario: [Cards] - Validar Mensagem de Cliente Sem Cartao Disponivel e Solicitou Segunda Via
    Dado que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "user_with_duplicate_requested_cards" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes
    E valido que o usuario nao possui cartoes
    E solicitou segunda via do cartao
    E valido que o botao "Segunda via do cartão" do carrossel esta presente na tela
    E valido que o botao "Configurações" do carrossel nao esta presente na tela

  @ios01 @and01
  Cenario: [Cards] - Validar Tela de Rastreio Segunda Via Cartao Orbi
    Dado que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "user_with_duplicate_requested_cards" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes
    Quando clico no atalho do carrossel "Segunda via do cartão" na tela "Cartões"
    Entao estou na tela de Rastreio de Segunda via de Cartao Orbi
    E valido que o titulo da tela de rastreio esta correto
    E valido que a descricao da tela de rastreio esta correta
    E valido que a lista de etapas do cartao esta correta
    E valido que o texto do botao de desbloquear cartao esta correto

  @ios01 @and01
  Cenario: [Cards] - Validar desbloqueio de segunda via de Cartao Multiplo
    Dado que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "user_with_duplicate_requested_cards" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes
    Quando clico no atalho do carrossel "Segunda via do cartão" na tela "Cartões"
    Entao estou na tela de Rastreio de Segunda via de Cartao Orbi
    E valido que o titulo da tela de rastreio esta correto
    E valido que a descricao da tela de rastreio esta correta
    E valido que a lista de etapas do cartao esta correta
    E valido que o texto do botao de desbloquear cartao esta correto
    Quando clico no botao para Desbloquear o cartao
    Entao estou na tela de informar o codigo de validacao
    E valido que o titulo da tela de validacao esta correto
    E valido que o numero de telefone esta mascarado
    E valido que o botao de enviar um novo codigo esta
  #[WIP] Aguardando correção de bug [422276] para continuar tarefa [370865]
#    Quando informo um codigo
#    Entao estou na tela de validar os ultimos 4 digitos do cartao
#    E valido o titulo da tela de validar os ultimos 4 digitos do cartao
#    E valido a descricao da tela de validar os ultimos 4 digitos do cartao
#    Quando digito os ultimos 4 digitos do cartao
#    Entao estou na tela de validar o cvv do cartao
#    E valido o titulo da tela de validar o cvv do cartao
#    E valido a descricao da tela de validar o cvv do cartao
#    Quando digito o Cvv do cartao
#    Entao estou na tela de definir a senha do novo cartao
#    E valido que o titulo da tela de nova senha esta correto
#    E valido que a descricao da tela de nova senha esta correta
#    E valido que o botao de dicas de senha esta correto
#    Quando informo uma senha valida para o novo cartao
#    Entao estou na tela de confirmar a senha do novo cartao
#    E valido que o titulo da tela de confirmar senha esta correto
#    E valido que a descricao da tela de confirmar senha esta correta
#    #TODO: verificar viabilidade de concluir o desbloqueio e resetar a massa ao fim do fluxo