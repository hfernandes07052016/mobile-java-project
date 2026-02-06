# language: pt

@homecards
Funcionalidade: [CARDS] - Meu Cartao OrbiBank de Home de Cards

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_installment_plans" e senha "default_password_cards" e estou na tela Home
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes
    Quando clico no botao "Configurações" do carrossel na tela "Cartões"
    Entao valido que estou na tela de configuracoes do cartao orbi bank

  @and01 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar Funcionalidade ativar e desativar compras por aproximacao no MultiApp OrbiBank
    E valido que a opcao "Compras por aproximação" esta visivel na tela de configuracao do cartao orbi bank
    Quando clico na opcao Desativar contactless na tela de configuracao do Cartao Orbi Bank
    Entao valido mensagem de desativacao de compras por aproximacao e confirmo
    Quando clico na opcao Ativar contactless na tela de configuracao do Cartao Orbi Bank
    Entao valido mensagem de ativacao de compras por aproximacao e confirmo
    Quando clico na opcao Ativar contactless na tela de configuracao do Cartao Orbi Bank
    Entao valido mensagem de desativacao de compras por aproximacao e confirmo
    Quando clico na opcao Desativar contactless na tela de configuracao do Cartao Orbi Bank

  @and01 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar Funcionalidade ativar e desativar aviso viagem no MultiApp OrbiBank
    E valido que a opcao "Aviso viagem" esta visivel na tela de configuracao do cartao orbi bank
    Quando clico na opcao Ativar aviso viagem na tela de configuracao do Cartao Orbi Bank
    Entao valido mensagem de ativacao de aviso viagem e confirmo
    Quando clico na opcao Desativar aviso viagem na tela de configuracao do Cartao Orbi Bank
    Entao valido mensagem de desativacao de aviso viagem e confirmo

  @and01 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar Funcionalidade ativar e desativar bloqueio temporario fisico no MultiApp OrbiBank
    Quando clico em "Bloqueios"
    Entao valido que a opcao "Bloquear cartão temporariamente" esta visivel na tela de configuracao do cartao orbi bank
    Quando clico na opcao Ativar bloqueio temporario fisico na tela de configuracao do Cartao Orbi Bank
    Entao valido mensagem de bloqueio temporario de MultiApp fisico e confirmo
    Quando clico na opcao Desativar bloqueio temporario fisico na tela de configuracao do Cartao Orbi Bank
    Entao valido mensagem de desbloqueio temporario de MultiApp fisico e confirmo

  @and01 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar Tela Esqueci Minha Senha Cartao Orbi Bank
    Quando clico na opcao "Esqueci minha senha" na tela de configuracao do Cartao Orbi Bank
    Entao valido que a tela de Esqueci minha Senha foi carregada com sucesso
    Quando clico no botao Criar nova Senha
    Entao estou na tela de informar o codigo de validacao
    E valido que o titulo da tela de validacao esta correto
    E valido que o numero de telefone esta mascarado
    E valido que o botao de enviar um novo codigo esta correto
    #TODO: Aguardando correção #422276
#    Quando informo um codigo
#    Entao valido que a tela para cadastrar nova senha foi carregada com sucesso
#    Quando informo uma senha valida para cadastrar
#    E clico em Continuar para cadastrar a nova senha
#    Quando confirmo a senha valida para cadastrar
#    E clico em Continuar para cadastrar a nova senha
#    Entao valido que o popup de senha cadastrada com sucesso foi carregado com sucesso

  @and01 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar Tela Esqueci Minha Senha Cartao Orbi Bank - Senha Invalida
    Quando clico na opcao "Esqueci minha senha" na tela de configuracao do Cartao Orbi Bank
    Entao valido que a tela de Esqueci minha Senha foi carregada com sucesso
    Quando clico no botao Criar nova Senha
    Entao estou na tela de informar o codigo de validacao
    E valido que o titulo da tela de validacao esta correto
    E valido que o numero de telefone esta mascarado
    E valido que o botao de enviar um novo codigo esta correto
    #TODO: Aguardando correção #422276
#    Quando informo um codigo
#    Entao valido que a tela para cadastrar nova senha foi carregada com sucesso
#    Quando informo uma sequencia numerica para cadastrar como nova senha
#    Entao valido que a senha cadastrada e invalida
#    Quando apago a senha inserida
#    Quando informo uma sequencia de digitos iguais para cadastrar como nova senha
#    Entao valido que a senha cadastrada e invalida
#    Quando apago a senha inserida
#    Quando informo o "ano de nascimento" do usuario para cadastrar como nova senha
#    Entao valido que a senha cadastrada e invalida
#    Quando apago a senha inserida
#    Quando informo o "ano e mes de nascimento" do usuario para cadastrar como nova senha
#    Entao valido que a senha cadastrada e invalida
#    Quando apago a senha inserida
#    Quando informo o "mes e ano de nascimento" do usuario para cadastrar como nova senha
#    Entao valido que a senha cadastrada e invalida
#    Quando apago a senha inserida
#    Quando informo o "dia e ano de nascimento" do usuario para cadastrar como nova senha
#    Entao valido que a senha cadastrada e invalida
#    Quando apago a senha inserida
#    Quando informo o "ano e dia de nascimento" do usuario para cadastrar como nova senha
#    Entao valido que a senha cadastrada e invalida
#    Quando apago a senha inserida
#    Quando informo o "dia e mes de nascimento" do usuario para cadastrar como nova senha
#    Entao valido que a senha cadastrada e invalida
#    Quando apago a senha inserida
#    Quando informo o "mes e dia de nascimento" do usuario para cadastrar como nova senha
#    Entao valido que a senha cadastrada e invalida