# language: pt

@onboarding @migration
Funcionalidade: [ONBOARDING] - Fluxos de criacao conta Orbi

  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios
  Cenario: [Onboarding] - Fluxo de criacao de conta digital com proposta aprovada - Migration
    Dado que e gerado uma cliente MC na Conductor
    E crio uma Conta Digital V2 para a cliente informando a origin "MIGRACAO_CBR_LOJA"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente Migration
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta migration aprovada "Agora só precisamos que você crie a sua senha de acesso, pode ser?"
    E cadastra a senha para utilizar no login do App
    Entao valido mensagem de boas vindas na home

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Fluxo de criacao de conta digital com proposta reprovado - Migration
    Dado que e gerado uma cliente MC na Conductor
    E crio uma Conta Digital V2 para a cliente informando a origin "MIGRACAO_CBR_LOJA"
    E a cliente esteja na tela inicial de boas vindas do App e clique em Oba Legal
    Quando a cliente esteja na Segunda tela de boas vindas do App
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente Migration
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "DENIED" no topico de propostas analisadas do kafka
    E confirmo que a proposta de conta foi "DENIED"
    Entao a cliente e direcionada para a tela inicial do App

    ### Ajustar os cenários após averiguação das aprovações das propostas
#  @and02 @ios07 @integrationandroid @integrationios
#  Cenario: [Onboarding] - Fluxo de criacao de conta digital com proposta em analise - Migration
#    Dado que e gerado uma cliente MC na Conductor
#    E crio uma Conta Digital V2 para a cliente informando a origin "MIGRACAO_CBR_LOJA"
#    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
#    E que seja o primeiro acesso do cliente
#    Quando a cliente insere o CPF
#    E clico em continuar na tela de login
#    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
#    E solicito o envio do código via "EMAIL"
#    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
#    E extraio o token da mensagem do kafka para email
#    Quando insiro o codigo enviado para o usuario
#    E realize o aceite do termo de uso cliente Migration
#    E permite acesso a localizacao
#    E cadastre a biometria 1:1
#    E envio a proposta com status "ANALYSIS" no topico de propostas analisadas do kafka
#    E confirmo que a proposta de conta foi "ANALYSIS"
#    E valido a mensagem de sucesso de conta migration aprovada "Agora só precisamos que você crie a sua senha de acesso, pode ser?"
#    E cadastra a senha para utilizar no login do App
#    Entao valido mensagem de boas vindas na home
#
#  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios
#  Cenario: [Onboarding] - Fluxo de criacao de conta digital - Migration - Sem Permitir Localizacao
#    Dado que e gerado uma cliente MC na Conductor
#    E crio uma Conta Digital V2 para a cliente informando a origin "MIGRACAO_CBR_LOJA"
#    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
#    E que seja o primeiro acesso do cliente
#    Quando a cliente insere o CPF
#    E clico em continuar na tela de login
#    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
#    E solicito o envio do código via "EMAIL"
#    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
#    E extraio o token da mensagem do kafka para email
#    Quando insiro o codigo enviado para o usuario
#    E realize o aceite do termo de uso cliente Migration
#    E nao permite acesso a localizacao
#    E cadastre a biometria 1:1
#    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
#    E valido a mensagem de sucesso de conta migration aprovada "Agora só precisamos que você crie a sua senha de acesso, pode ser?"
#    E cadastra a senha para utilizar no login do App
#    Entao valido mensagem de boas vindas na home

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Fluxo de criacao de conta Migation (Sem aceitar termos)
    Dado que e gerado uma cliente MC na Conductor
    E crio uma Conta Digital V2 para a cliente informando a origin "MIGRACAO_CBR_LOJA"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E nao realize o aceite do termo de uso

  @and02 @ios07 @integrationandroid @integrationios @analise
  Cenario: [Onboarding] - Fluxo de criacao de conta Migation com retorno a tela de termos (Android)
    Dado que e gerado uma cliente MC na Conductor
    E crio uma Conta Digital V2 para a cliente informando a origin "MIGRACAO_CBR_LOJA"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente Migration
    E permite acesso a localizacao
    E volto para tela de login unificado
