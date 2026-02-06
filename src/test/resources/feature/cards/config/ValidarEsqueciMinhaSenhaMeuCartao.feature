# language: pt

@configcartoes
Funcionalidade: Esqueci Minha Senha - Visualizar Senha Meu Cartao

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "default_user_cards" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes
    Quando clico no botao "Configurações" do carrossel na tela "Cartões"
    Entao valido que estou na tela de configuracoes do cartao orbi bank

  @ios01 @and01 @smokeios
  Cenario: [Cards] - Validar Tela Esqueci Minha Senha - Validar Senha Meu Cartao
    Quando clico na opcao "Esqueci minha senha" na tela de configuracao do Cartao Orbi Bank
    Entao valido que a tela de Esqueci minha Senha foi carregada com sucesso
    Quando clico no botao para receber um codigo SMS
    Entao estou na tela de informar o codigo de validacao
    E valido que o titulo da tela de validacao esta correto
    E valido que o numero de telefone esta mascarado
    Quando informo um codigo
    Entao valido que a tela de informacao de visualizacao da senha do cartao foi carregada com sucesso
    Quando clico em visualizar a senha do cartao
    Entao valido que a tela mostrando a senha do cartao do cliente foi carregada com sucesso
    Quando clico no botao voltar ao inicio na tela de visualizacao da senha
    Entao valido que estou na tela de configuracoes do cartao orbi bank