# language: pt

@login @identity @pbi579362
Funcionalidade: [ONBOARDING_LOGIN] Efetuar login no app Orbi
  Como Cliente Orbi
  Quero logar no Orbi com a senha correta
  Para poder validar o acesso corretamente

  @and02 @ios01 @integrationandroid
  Cenario: [Onboarding] - Usuaria deseja acessar o App Orbi
    Dado que e gerado uma cliente MC na Conductor
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o CPF
    E insiro a senha e clico em logar
    Entao valido mensagem de boas vindas na home

  @and02 @ios02 @integrationandroid @test
  Cenario: [Onboarding] - Usuaria deseja acessar o App Orbi - incorreta ou bloqueada.
    Dado que e gerado uma cliente MC na Conductor
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o CPF
    E insiro a senha em uma conta existente "123456" e clico em logar
    Entao valido o titulo "Senha Incorreta" e a mensagem de erro "Você ainda tem duas tentativas de acesso. Por favor, tente novamente, ou se preferir, crie uma nova senha de acesso."
    E clico no botao tentar novamente
    E Clico no botao continuar na tela de login input senha
    Entao valido o titulo "Senha Incorreta" e a mensagem de erro "Você ainda tem uma tentativa de acesso. Por favor, tente novamente, ou se preferir, crie uma nova senha de acesso."
    E clico no botao tentar novamente
    Quando Clico no botao continuar na tela de login input senha
    Entao valido o titulo "Sua senha foi bloqueada" e a mensagem de erro "Poxa, você atingiu o número de tentativas, viu? Por questões de segurança, sua senha foi bloqueada, mas você pode criar uma nova para acessar sua conta."
    E fecho a janela de erro
    Quando Clico no botao continuar na tela de login input senha novamente
    Entao valido o titulo "Sua senha foi bloqueada" e a mensagem de erro "Poxa, você atingiu o número de tentativas, viu? Por questões de segurança, sua senha foi bloqueada, mas você pode criar uma nova para acessar sua conta."

  @and02 @ios07 @integrationandroid
  Cenario: [Onboarding] - Usuaria nao tem acesso ao App Orbi
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o cpf "84557418000"
    E insiro a senha em uma conta existente "123456" e clico em logar
    Entao valida que o botao Continuar esta "desabilitado"

  @and02 @ios07 @integrationandroid
  Cenario: [Onboarding] - Usuaria tenta acessa o App Orbi com CPF de 10 digitos
    Dado que e gerado uma cliente MC na Conductor
    E gero um novo device Id
    E crio uma Conta Digital V2 para a cliente informando a origin "APP_ORBI"
    Quando a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    Quando a cliente insere o cpf "2428717006"
    E insiro a senha e clico em logar
    Entao valida que o botao Continuar esta "desabilitado"

