#language: pt

@identity @passwordrecovery
Funcionalidade: [ONBOARDING_RECUPERACAO_SENHA] Recuperar Senha Orbi
  Como Cliente Orbi
  Quero recuperar senha para acesso ao app Orbi

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Solicitar Redefinicao De Senha via botao esqueci minha senha
    Dado que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o CPF
    E acesso a funcionalidade esqueci minha senha
    Entao valido a tela da funcionalidade esqueci minha senha
    Quando clico no botao enviar token
    E consulto na api do kafka o Grupo "orbi" e Topico "SMS_MESSAGE_EVENTS"
    Entao no response deve exibir a mensagem "Seu codigo para alterar senha:"
    E extraio um token da mensagem do Kafka
    Quando insiro o token para validacao
    E redefine a senha para utilizar no login do App
    Entao redireciona para a tela de senha
    Quando insiro a senha e clico em logar
    Entao valido mensagem de boas vindas na home

  @and02 @ios05 @integrationandroid @integrationios
  Cenario: [Onboarding] - Solicitar Redefinicao De Senha apos inserir senha incorreta no login
    Dado que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o CPF
    Entao redireciona para a tela de senha
    Quando insiro uma senha invalida e clico em continuar
    E acesso a funcionalidade esqueci minha senha apos digitar senha invalida
    Entao valido a tela da funcionalidade esqueci minha senha
    Quando clico no botao enviar token
    E consulto na api do kafka o Grupo "orbi" e Topico "SMS_MESSAGE_EVENTS"
    Entao no response deve exibir a mensagem "Seu codigo para alterar senha:"
    E extraio um token da mensagem do Kafka
    Quando insiro o token para validacao
    E redefine a senha para utilizar no login do App
    Entao redireciona para a tela de senha
    Quando insiro a senha e clico em logar
    Entao valido mensagem de boas vindas na home

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Solicitar Redefinicao De Senha Nao Tendo Mais Acesso Ao Celular Cadastrado
    Dado que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o CPF
    E acesso a funcionalidade esqueci minha senha
    Entao valido a tela da funcionalidade esqueci minha senha
    Quando clico no botao nao tem mais acesso a esse numero
    Entao valido a tela nao tenho acesso ao numero e volto
    Quando Clico no botao ok entendi
    Entao redireciona para a tela de senha

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Solicitar Redefinicao De Senha Com Uma senha Invalida
    Dado que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o CPF
    E acesso a funcionalidade esqueci minha senha
    Entao valido a tela da funcionalidade esqueci minha senha
    Quando clico no botao enviar token
    E consulto na api do kafka o Grupo "orbi" e Topico "SMS_MESSAGE_EVENTS"
    Entao no response deve exibir a mensagem "Seu codigo para alterar senha:"
    E extraio um token da mensagem do Kafka
    Quando insiro o token para validacao
    E cadastra uma senha invalida para utilizar no login do App
    Entao exibira um bottomSheet informando que a senha não atende aos requisitos minimos

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Solicitar Redefinicao De Senha Com multiplas tentativas de inserção de token incorreto
    Dado que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o CPF
    E acesso a funcionalidade esqueci minha senha
    Entao valido a tela da funcionalidade esqueci minha senha
    Quando clico no botao enviar token
    E limpo na api do kafka o Grupo "orbi" e Topico "SMS_MESSAGE_EVENTS"
    E insiro o token incorretamente quatro vezes
    Entao exibira um bottomSheet com a mensagem "Poxa, não conseguimos concluir sua solicitação agora. Você pode tentar de novo após 24h, tudo bem?"

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Solicitar Multiplas Tentativas de envio de token
    Dado que e gerado uma cliente MC na Conductor
    E cadastro a cliente na WhiteList
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o CPF
    E acesso a funcionalidade esqueci minha senha
    Entao valido a tela da funcionalidade esqueci minha senha
    Quando clico no botao enviar token e volto para a tela de senha
    Entao acesso a funcionalidade esqueci minha senha
    Quando clico no botao enviar token e volto para a tela de senha
    Entao acesso a funcionalidade esqueci minha senha
    Quando clico no botao enviar token e volto para a tela de senha
    E acesso a funcionalidade esqueci minha senha
    E limpo na api do kafka o Grupo "orbi" e Topico "SMS_MESSAGE_EVENTS"
    Entao exibira um bottomSheet com a mensagem "Poxa, não conseguimos concluir sua solicitação agora. Você pode tentar de novo após 24h, tudo bem?"