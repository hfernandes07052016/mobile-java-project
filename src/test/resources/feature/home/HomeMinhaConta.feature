# language: pt

@home
Funcionalidade: [HOME] - Consultar dados da conta do usuario
  Como: Renata
  Quero: Consultar os dados da conta, compartilhar dados, consultar Perfil e sair do Orbi
  Para: Permitir que acesse meus dados da conta e perfiil e compartilhe os dados da conta

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    E que me autentico no app Orbi utilizando o usuario "99378880690"
    E insiro a senha "010203" e clico em logar

#  @and01 @ios05 @regressionandroid @regressionios @pbi273508 avaliar porque está falhando @mailton
#  Cenario: [Home] - Validar informacoes da conta do usuario Orbi
#    Quando estou na tela de Home do Orbi
#    Entao clico no botao Perfil do Usuario na Home
#    E estou na tela de Minha Conta da Home
#    E valido os dados do usuario "Antonella Felix Domingues" agencia "Agência 0001" conta "Conta 060874262-8" e banco "374 - Realize CFI S/A"
#    Entao clico a opcao "Perfil" na lista da Minha Conta da Home
#    Quando estou na tela de Perfil do usuario
#    Entao clico na opcao "Dados pessoais" do Perfil da Home
#    E estou na tela de "Dados pessoais" dentro de Perfil da Home
#    E estou em Dados pessoais retorno para a tela "Perfil"
#    Quando estou na tela de Perfil do usuario
#    E estou em Perfil retorno para a tela "Minha conta"
#    Quando estou na tela de Minha Conta da Home
#    Entao clico a opcao "Ajuda" na lista da Minha Conta da Home
#    Quando estou na tela de Ajuda da Home
#    E estou em Ajuda retorno para a tela "Minha conta"
#    Quando estou na tela de Minha Conta da Home
#    Entao clico no botao Sair do App
#    E confirmo o logout do Orbi a mensagem "Você sempre poderá entrar novamente."
#    E que estou na tela de login do orbi deslogada

  @and02 @ios05 @smokeandroid @smokeios
  Cenario: [Home] - Validar informacao dos dados da conta do usuario do Orbi
    Quando estou na tela de Home do Orbi
    Entao clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E valido os dados do usuario "Bate Peixoito" agencia "Agência: 0001" conta "Conta: 058640935-8" e banco "374 - Realize CFI S/A"

  @and02 @ios03 @integrationandroid
  Cenario: [Home] - Validar botao Compartilhar os dados da conta
    Quando estou na tela de Home do Orbi
    Entao clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E clico no botao Compartilhar dados da conta
    E valido texto do botao compartilhar na screen "Olá! Esses são os dados da minha conta no Orbi:  374 - Realize CFI S/A Bate Peixoito CPF: 99378880690 Agência: 0001  Conta: 058640935-8  Tipo de Conta: Conta de Pagamento"

  @and02 @ios03 @integrationandroid @integrationios
  Cenario: [Home] - Validar Logout do Orbi
    Quando estou na tela de Home do Orbi
    Entao clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    Entao clico no botao Sair do App
    E confirmo o logout do Orbi a mensagem "Você sempre poderá entrar novamente."
    E que estou na tela de login do orbi deslogada