#language: pt

@onboarding @cpf
Funcionalidade: [ONBOARDING] -TELAS_INICIAIS- Validacao telas de onboarding do Orbi
  Como Cliente Orbi
  Quero acessar as telas de onboarding (iniciais) antes de logar no Orbi
  Para validar definir o fluxo a ser seguido no Orbi

  @and02 @ios01 @integrationandroid @integrationios
  Esquema do Cenario: [Onboarding] - Retornar Erro quando inserir um CPF incorreto
    Dado a cliente esteja na tela inicial de boas vindas do App e clique em Oba Legal
    Quando a cliente esteja na Segunda tela de boas vindas do App
    E que seja o primeiro acesso do cliente
    E o botao Continuar deve ficar "<STATUS BOTAO>" no fluxo de primeiro acesso
    Quando a cliente insere o cpf "<CPF>"
    Entao visualiza a mensagem de erro "<MENSAGEM>"
    E o botao Continuar deve ficar "<RESULTADO ESPERADO>"

    Exemplos:
      | STATUS BOTAO | CPF          | MENSAGEM     | RESULTADO ESPERADO |
      | desabilitado | 22150720167  |              | habilitado         |
      | desabilitado | 17734532493  | CPF inválido | desabilitado       |
      | desabilitado | QWERT0720167 |              | desabilitado       |
      | desabilitado |              |              | desabilitado       |

  @and02 @ios02 @integrationandroid @integrationios
  Cenario: [Onboarding] - Fluxo de Migracao CCR para MC no BB "1º acesso com criação de senha"
    Dado que e gerado uma cliente MC na Conductor
    E crio uma Conta Digital V2 para a cliente informando a origin "MIGRACAO_CBR_LOJA"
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
    Entao a cliente e direcionada para a tela de "Termos de Condições de uso do App Orbi Bank"

  @and02 @ios03 @integrationandroid @integrationios
  Cenario: [Onboarding] - Avancar para fluxo "Criacao da conta", cliente Meu Cartao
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
    Entao a cliente e direcionada para a tela de "Termos de Uso do Programa de Benefícios Estilo Orbi"

  @and02 @ios04 @integrationandroid @integrationios
  Cenario: [Onboarding] - Aguardar contratacao da conta no App Orbi - Usuario MC e esta na Whitelist
    Dado que e gerado uma cliente MC na Conductor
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
    Entao a cliente e direcionada para a tela de "Termos de Uso do Programa de Benefícios Estilo Orbi"

  @and02 @ios04 @integrationandroid @integrationios
  Cenario: [Onboarding] - Avancar para o fluxo "Insira sua senha"
    Dado a cliente esteja na tela inicial de boas vindas do App e clique em Oba Legal
    Quando a cliente esteja na Segunda tela de boas vindas do App
    E que seja o primeiro acesso do cliente
    Quando que me autentico no app Orbi utilizando o usuario "12077106441"
    E clico em continuar na tela de login
    Entao valido a descricao "Olá Antonia, insira sua senha Orbi Bank"