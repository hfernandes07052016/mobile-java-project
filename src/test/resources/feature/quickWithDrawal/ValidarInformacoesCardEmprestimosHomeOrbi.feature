# language: pt

@saquerapido @cardquickwithdrawalinformation

Funcionalidade: [SAQUE_RAPIDO] - Exibir card de Saque Rapido para cliente com Limite de emprestimo
  Como um cliente Orbi
  Quero visualizar informacoes de Saque Rapido
  Para que eu possa ter a opcao de adquirir um emprestimo

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app

  @and02 @smokeandroid @ios01 @smokeios @cardquickwithdrawalinformationios @cardquickwithdrawalinformationandroid
  Esquema do Cenario: [SAQUE_RAPIDO] - Validar exibicao do card de emprestimos na home do orbi para cliente <limit> limite
    Quando estou logado no app Orbi com usuario "<user>" e senha "mobile_bff_password_SaqueRapido"
    Entao o card de emprestimos e apresentado

    Exemplos:
    | limit | user                          |
    | com   | username_client_with_limit    |
    | sem   | username_client_without_limit |

  @and02 @smokeandroid @ios01 @smokeios @cardquickwithdrawalinformationios @cardquickwithdrawalinformationandroid
  Cenario: [SAQUE_RAPIDO] - Validar direcionamento para o menu de emprestimos
    E estou logado no app Orbi com usuario "username_client_with_limit" e senha "mobile_bff_password_SaqueRapido"
    E navego ate o card de emprestimos
    Quando clico no card de emprestimos
    Entao a home de emprestimos e apresentada