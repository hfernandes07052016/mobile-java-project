# language: pt

@home
Funcionalidade: [HOME] - Consultar perfil do usuario
  Como: Renata
  Quero: Consultar os dados do perfil, alterar dados do perfil
  Para: Permitir que acesse meus dados do perfil e edite dados do perfil

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    E que me autentico no app Orbi utilizando o usuario "99378880690"
    E insiro a senha "010203" e clico em logar

  @ios05 @and02 @smokeandroid @smokeios
  Cenario: [Home] - Validar dados pessoais do perfil do usuario
    Quando estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E clico a opcao "Perfil" na lista da Minha Conta da Home
    Quando estou na tela de Perfil do usuario
    Entao clico na opcao "Dados pessoais" do Perfil da Home
    E estou na tela de "Dados pessoais" dentro de Perfil da Home
    E valido o nome "BATE PEIXOITO" cpf "***.***.806-90" e data nascimento "21/12/1971" dos dados do usuario no Perfil

  @ios01 @and02
  Cenario: [Home] - Inserir o nome da mae no perfil do usuario
    Quando estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E clico a opcao "Perfil" na lista da Minha Conta da Home
    Quando estou na tela de Perfil do usuario
    E clico na opcao "Dados pessoais" do Perfil da Home
    E estou na tela de "Dados pessoais" dentro de Perfil da Home
    Quando insiro o nome da mae "Maria Ana"
    E clico em salvar
    Entao estou na tela de Perfil do usuario

#  @ios03 @and02 @integrationios
#  Cenario: [Home] - Alterar ocupacao e renda perfil do usuario
#    Quando estou na tela de Home do Orbi
#    E clico no botao Perfil do Usuario na Home
#    E estou na tela de Meu Orbi da Home
#    E clico a opcao "Perfil" na lista da Minha Conta da Home
#    Quando estou na tela de Perfil do usuario
#    E clico na opcao "Ocupação e renda" do Perfil da Home
#    Quando seleciono a ocupacao atual "Liberal"
#    E clico em salvar e continuar
#    Quando seleciono a renda de "1.500,00"
#    E clico em salvar
#    Entao estou na tela de Perfil do usuario

  @ios03 @and02 @integrationios
  Cenario: [Home] - Alterar patrimonio perfil do usuario
    Quando estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    E clico a opcao "Perfil" na lista da Minha Conta da Home
    Quando estou na tela de Perfil do usuario
    E clico na opcao "Patrimônio" do Perfil da Home
    Quando seleciono a faixa de "10.000,00"
    E clico em salvar
    Entao estou na tela de Perfil do usuario

#  @ios05 @and02
#  Cenario: [Home] - Inserir o endereco no perfil do usuario
#    Quando estou na tela de Home do Orbi
#    E clico no botao Perfil do Usuario na Home
#    E estou na tela de Meu Orbi da Home
#    E clico a opcao "Perfil" na lista da Minha Conta da Home
#    Quando estou na tela de Perfil do usuario
#    E clico na opcao "Endereço" do Perfil da Home
#    Quando insiro o numero "100"
#    E insiro o complemento "Casa 230"
#    E clico em salvar
#    Entao estou na tela de Perfil do usuario


  @ios05 @and02 @integrationandroid @integrationios
  Cenario: [Home] - Validar a alteracao de nome de preferencia do usuario com sucesso
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E clico a opcao "Perfil" na lista da Minha Conta da Home
    E clico na opcao "Nome de preferência" do Perfil da Home
    E estou na tela de "Alterar nome de preferência" dentro de Perfil da Home
    Quando insiro o novo nome de preferencia "Maitê" no Perfil
    E clico no botao Alterar no Perfil
    Entao verifico que o nome foi alterado na tela do Perfil

  @ios05 @and02 @integrationandroid @smokeandroid
  Esquema do Cenario: [Home] - Validar a alteracao de numero de celular do usuario com sucesso
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E clico a opcao "Perfil" na lista da Minha Conta da Home
    E clico na opcao "Celular" do Perfil da Home
    E estou na tela de "Alterar número de celular cadastrado" dentro de Perfil da Home
    Quando insiro o novo celular "<numeroNovo>" no Perfil
    E clico no botao Alterar no Perfil
    Entao verifico o novo numero de celular "<validarNovoNumero>"

    Exemplos:
      | numeroNovo  | validarNovoNumero   |
      | 32984571515 | (32) 98457-1515     |
      | 32984571516 | (32) 98457-1516     |

  @ios05 @and02 @integrationandroid @smokeandroid
  Esquema do Cenario: [Home] - Validar a alteracao de email do usuario com sucesso
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E clico a opcao "Perfil" na lista da Minha Conta da Home
    E clico na opcao "E-mail" do Perfil da Home
    Quando insiro o novo email "<emailNovo>" no Perfil
    E clico no botao Alterar no Perfil
    Entao verifico o novo email "<validarEmailNovo>"

    Exemplos:
      | emailNovo       | validarEmailNovo    |
      | teste@gmail.com | TESTE@GMAIL.COM     |


