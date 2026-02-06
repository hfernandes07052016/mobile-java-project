#language: pt

@onboarding @pbi599037
Funcionalidade: [ONBOARDING] - Fluxo de validacao da identidade do cliente

  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios
  Cenario: [Onboarding] - Validacao de identidade por SMS com cliente ja cadastrado no Orbi
    Dado que e gerado uma cliente MC na Conductor
    E gero um novo device Id
    E registro um OptIn para cliente "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
    E solicito o envio do código via "SMS"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
    E extraio o token da mensagem do kafka para sms
    Quando insiro o codigo enviado para o usuario
    Entao verifico a mensagem informando que o cliente ja tem cadastro "MESSAGE_ALREADY_REGISTERED_APP_ORBI"

  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios
  Cenario: [Onboarding] - Validacao de identidade informando código incorreto
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o token para validacao incorreto
    Entao deve ser apresentada a mensagem "Código incorreto. Você ainda tem duas tentativas"

  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios
  Cenario: [Onboarding] - Validacao de identidade por SMS com usuario fora da whitelist do app Orbi
    Dado que e gerado uma cliente MC na Conductor
    E que me autentico na API de BackEnd
    E gero um novo device Id
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
    E solicito o envio do código via "SMS"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
    E extraio o token da mensagem do kafka para sms
    Quando insiro o codigo enviado para o usuario
    Entao a cliente e direcionada para a tela de "Termos de Uso do Programa de Benefícios Estilo Orbi"

