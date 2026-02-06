# language: pt

@onboarding @mc
Funcionalidade: [ONBOARDING] - Fluxos de criacao conta Orbi

  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios
  Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com proposta aprovada
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja na tela inicial de boas vindas do App e clique em Oba Legal
    Quando a cliente esteja na Segunda tela de boas vindas do App
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
    E solicito o envio do código via "SMS"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "SMS_MESSAGE_EVENTS"
    E extraio o token da mensagem do kafka para sms
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E valido o subtitulo "Nós precisamos que você permita o compartilhamento de sua localização."
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    E valido o titulo de dados pessoais "Confirme seus dados pessoais"
    E cadastrar o telefone do usuario
    E cadastrar o email do usuario
    E cadastrar o endereco do usuario
    E cadastrar a ocupacao
    E cadastrar o patrimonio
    Quando clico no botao salvar e continuar
    E cadastra a senha para utilizar no login do App
    Entao valido mensagem de boas vindas na home

  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios @pbi601371 @pbi600418
  Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com proposta aprovada - Cadastro Simplificado
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E valido o subtitulo "Nós precisamos que você permita o compartilhamento de sua localização."
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    E valido o titulo de dados pessoais "Confirme seus dados pessoais"
    Quando clico no botao salvar e continuar
    E cadastra a senha para utilizar no login do App
    Entao valido mensagem de boas vindas na home

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com CEP Unico
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    E cadastrar o endereco do usuario com cep unico
    Quando clico no botao salvar e continuar
    E cadastra a senha para utilizar no login do App
    Entao valido mensagem de boas vindas na home

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com CEP Unico - Sem Permitir acesso a localizacao
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E nao permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    Quando clico no botao salvar e continuar
    E cadastra a senha para utilizar no login do App
    Entao valido mensagem de boas vindas na home

  @and02 @ios07 @integrationandroid @integrationios
  Esquema do Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com Telefone Invalido
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    Entao cadastrar um "<Telefone>" invalido do usuario

    Exemplos:
      | Telefone   |
      | 000#00-000 |
      | 00000a000  |
      | 9809%0909  |
      | 000#00-000 |
      | teste@test |

  @and02 @ios07 @integrationandroid @integrationios
  Esquema do Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com Email Invalido
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    Entao cadastrar "<Email>" invalido do usuario

    Exemplos:
      | Email         |
      | testgmail.com |
      | test@gmail    |
      | @gmail.com    |

  @and02 @ios07 @integrationandroid  @integrationios @smokeios
  Esquema do Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com CEP Invalido
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    Entao validar "<Mensagem>" cadastrando "<CEP>" invalido de um usuario

    Exemplos:
      | CEP      | Mensagem              |
      | 00000000 | Informe um CEP válido |
      | 000as000 |                       |
      | 0*&00000 |                       |
      | 12345678 | Informe um CEP válido |

  @and02 @ios07 @integrationandroid @integrationios  @smokeios @smokeandroid
  Esquema do Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com numero Invalido
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    E cadastrar o cep do usuario
    Entao cadastrar o "<Numero>" invalido do usuario

    Exemplos:
      | Numero |
      | as     |
      | @#$    |
      | 12-4   |
      | 12a    |

  @and02 @ios07 @integrationandroid @integrationios
  Esquema do Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com Ocupacao e Patrimonio
    Dado que crio uma conta na Conductor sem uma ocupacao e pratrimonio definidos
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    E cadastrar a "<ocupacao>" do usuario
    E cadastrar o <patrimonio> do usuario
    Quando clico no botao salvar e continuar
    E cadastra a senha para utilizar no login do App
    Entao valido que estou em home

    Exemplos:
      | ocupacao            | patrimonio |
      | assalariado         | 5000       |
      | autonomo            | 55500      |
      | prof.liberal        | 300000     |
      | outros              | 750000     |
      | aposentado          | 1000001    |
      | proprietario        | 750000     |
      | funcionario publico | 5000       |
      | universitario       | 1000001    |

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao sem Ocupacao
    Dado que crio uma conta na Conductor sem uma ocupacao e pratrimonio definidos
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    Entao valido a tela de ocupacao
    E valido que o botao continuar esta desativado

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com Ocupacao e Patrimonio selecionados
    Dado que crio uma conta na Conductor com uma ocupacao e patrimonio definidos
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    E ocupacao venha selecionada
    E patrimonio venha selecionado
    Quando clico no botao salvar e continuar
    E cadastra a senha para utilizar no login do App
    Entao valido mensagem de boas vindas na home

  @and02 @ios07 @integrationandroid @integrationios
  Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao sem Patrimonio
    Dado que crio uma conta na Conductor sem uma ocupacao e pratrimonio definidos
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E cadastre a biometria 1:1
    E envio a proposta com status "APPROVED" no topico de propostas analisadas do kafka
    E valido a mensagem de sucesso de conta aprovada "MESSAGE_BIOMETRIC_APPROVED"
    Entao valido a tela de patrimonio
    E valido que o botao continuar esta desativado

  @and02 @ios07 @integrationandroid @smokeandroid @integrationios
  Cenario: [Onboarding] - Onboarding fluxo de criacao de conta MC (Sem aceitar termos)
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E nao realize o aceite do termo de uso

    #app ios precisa ser corrigido para esse teste funcionar
  @and02 @ios07 @integrationandroid
  Cenario: [Onboarding] - Onboarding fluxo de criacao de conta MC com cancelamento do fluxo
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E realize o aceite do termo de uso cliente MC
    E permite acesso a localizacao
    E clico no botao fechar na tela de biometria facial
    Entao valido o popup com a mensagem "Ao optar por sair, algumas informações serão pedidas novamente em seu próximo acesso. Tem certeza que quer sair?"

  @and02 @ios07 @integrationandroid @integrationios @smokeandroid @smokeios
  Esquema do Cenario: [Onboarding] - Acessando termos na criacao de Conta Orbi para cliente Meu Cartao
    Dado que e gerado uma cliente MC na Conductor
    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que seja o primeiro acesso do cliente
    Quando a cliente insere o CPF
    E clico em continuar na tela de login
    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E solicito o envio do código via "EMAIL"
    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
    E extraio o token da mensagem do kafka para email
    Quando insiro o codigo enviado para o usuario
    E acesso o texto completo do termo "<termos>"
    Entao deve ser exibido o termo do trecho "<texto>"

    Exemplos:
      | termos                                                  | texto                                                          |
      | Termos de Condições de uso do App Orbi Bank             | A Política de Privacidade e de Proteção de Dados Pessoais da Realize Crédito |
      | Termo de Condições de Uso da Conta                      | na cidade de Porto Alegre, RS, inscrita CNPJ/ME                |
      | Termos de Uso do Programa de Benefícios Estilo Orbi     | é estabelecer as regras e condições para participação          |
      | Política de Privacidade e de Proteção de Dados Pessoais | sociedade anônima de capital fechado                           |

    ## NO MOMENTO EM HML A APROVACAO DE PROPOSTA ESTA MOCKADA E POR CONTA DISSO TODAS AS PROPOSTAS SAO APROVADAS
    #  @and02 @ios07 @integrationandroid @integrationios
#  Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com proposta reprovada
#    Dado que e gerado uma cliente MC na Conductor
#    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
#    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
#    E que seja o primeiro acesso do cliente
#    Quando a cliente insere o CPF
#    E clico em continuar na tela de login
#    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
#    E solicito o envio do código via "EMAIL"
#    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
#    E extraio o token da mensagem do kafka para email
#    Quando insiro o codigo enviado para o usuario
#    E realize o aceite do termo de uso cliente MC
#    E permite acesso a localizacao
#    E cadastre a biometria 1:1
#    E envio a proposta com status "DENIED" no topico de propostas analisadas do kafka
#    E confirmo que a proposta de conta foi "DENIED"
#    Entao a cliente e direcionada para a tela inicial do App

#  @and02 @ios07 @integrationandroid @integrationios
#  Cenario: [Onboarding] - Criacao de Conta Orbi para cliente Meu Cartao com proposta em analise
#    Dado que e gerado uma cliente MC na Conductor
#    E registro um OptIn para cliente "CLIENTE_CBR_LOJA"
#    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
#    E que seja o primeiro acesso do cliente
#    Quando a cliente insere o CPF
#    E clico em continuar na tela de login
#    Quando limpo na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
#    E solicito o envio do código via "EMAIL"
#    Quando consulto na api do kafka o Grupo "ORBI" e Topico "ORBI_EMAIL_EVENTS"
#    E extraio o token da mensagem do kafka para email
#    Quando insiro o codigo enviado para o usuario
#    E realize o aceite do termo de uso cliente MC
#    E permite acesso a localizacao
#    E cadastre a biometria 1:1
#    E envio a proposta com status "ANALYSIS" no topico de propostas analisadas do kafka
#    E confirmo que a proposta de conta foi "ANALYSIS"
#    Entao a cliente e direcionada para a tela inicial do App