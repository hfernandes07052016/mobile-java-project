# language: pt

@onboarding @multiapp-onboarding
Funcionalidade: [ONBOARDING] - Fluxos de criacao conta Orbi

  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios
  Cenario: [Onboarding] - Fluxo de criacao de conta digital - senha de confirmacao divergente
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF "10364450118" e selecionar o botao Continuar
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
    E solicito o envio do código via "SMS"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
    E extraio o token da mensagem do kafka para sms do contato default
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente Migration
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka com mock
    E valido a mensagem de sucesso de conta multiplo aprovada "MESSAGE_BIOMETRIC_APPROVED_MULTIAPP"
    E valido o titulo de criacao de senha cartao multiplo "Vamos criar uma nova senha para o seu cartão Orbi Bank"
    E verifico se o texto da tela de criacao de senha esta correto "MESSAGE_SAFE_PASSWORD"
    Quando clico no botao como criar uma senha segura
    E valido o texto do modal de criacao de senha segura do cartao multiplo
    Quando insiro uma senha valida de 4 digitos
    E insiro uma senha de 4 digitos diferente para confirmacao
    Entao valido a mesnsagem de erro de senha divergente "A senha não coincide com a informada anteriormente"
    Quando localizo o personId do cliente cartao multiplo com o CPF "10364450118"
    E localizo o accountId do cliente cartao multiplo pelo pesronId
    Entao realizo a exclusao do cliente cartao multiplo no mongo DB

#  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios
#  Cenario: [Onboarding] - Fluxo de criacao de conta digital com proposta aprovada - Multiplo
#    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
#    E que seja o primeiro acesso do cliente
#    Quando a cliente insere o CPF "12880785103" e selecionar o botao Continuar
#    Quando limpo na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
#    E solicito o envio do código via "SMS"
#    Quando consulto na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
#    E extraio o token da mensagem do kafka para sms do contato default
#    Quando insiro o codigo enviado para o usuario
#    E realize o aceite do termo de uso cliente Migration
#    E permite acesso a localizacao
#    E cadastre a biometria 1:1
#    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka com mock
#    E valido a mensagem de sucesso de conta multiplo aprovada "MESSAGE_BIOMETRIC_APPROVED_MULTIAPP"
#    E valido o titulo de criacao de senha cartao multiplo "Vamos criar uma nova senha para o seu cartão Orbi Bank"
#    E verifico se o texto da tela de criacao de senha esta correto "MESSAGE_SAFE_PASSWORD"
#    Quando insiro uma senha valida de 4 digitos
#    E insiro novamente a senha de 4 digitos para confirmacao
#    E valido a tela de senha alterada com sucesso
#    E valido o texto de senha de cartao multiplo alterada com sucesso "MESSAGE_COMPLETE_MULTIAPP_ONBOARDING"
#    Quando localizo o personId do cliente cartao multiplo com o CPF "12880785103"
#    E localizo o accountId do cliente cartao multiplo pelo pesronId
#    Entao realizo a exclusao do cliente cartao multiplo no mongo DB

