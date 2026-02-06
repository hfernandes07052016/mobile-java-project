# language: pt

@homecards
Funcionalidade: [CARDS] - Gerar Cartao Virtual da Conta

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    E que me autentico no app Orbi utilizando o usuario criado
    E insiro a senha "687017" e clico em logar

  @and01 @ios01 # @smokeandroid @smokeios - Ajustar pois está com erro na nova tela
  Cenario: [Cards] - Validar Tela Gerar Cartao Virtual da Conta
    Quando estou na tela de Home do Orbi
    E clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    E acesso a tela para gerar o cartao virtual da conta
    Entao valido que a tela de gerar cartao virtual foi carregada com sucesso
    Quando clico para ativar o cartao virtual da conta
    E clico em ativar token
    E clico em autenticar minha senha
    E informo a senha do cartao
    E clico em Continuar
    E informo a senha transacional
    E fecho a modal de ativacao do cartao virtual
    Entao valido que a tela de sucesso na ativacao do cartao virtual foi carregada com sucesso

  @and01 @ios01 @integrationandroid @integrationios
  Cenario: [Cards] - Validar Cartao Virtual da Conta gerado
    Quando estou na tela de Home do Orbi
    E clico no botao do menu Cartoes
    E estou na tela de Home de Cartoes
    E autentico no BFF com usuario criado recentemente
    E acesso a tela para gerar o cartao virtual da conta
    Entao valido que a tela de gerar cartao virtual foi carregada com sucesso
    Quando clico para ativar o cartao virtual da conta
    E clico em ativar token
    E clico em autenticar minha senha
    E informo a senha do cartao
    E clico em Continuar
    E informo a senha transacional
    E fecho a modal de ativacao do cartao virtual
    Entao valido que a tela de sucesso na ativacao do cartao virtual foi carregada com sucesso
    E consulto no BFF os cartoes criados desse usuario
    E valido que o cartao virtual da conta foi criado corretamente
