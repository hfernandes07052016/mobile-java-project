# language: pt

@SeguroPix

Funcionalidade: [INSURANCE] - Seguro Pix

  @ios02 @and02
  Cenário: [Insurance] - Validar direcionamento para a tela Home apos clicar em sair da tela do Seguro Pix
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "user_with_orbi_bank_card" e senha "default_password_cards" e estou na tela Home
    Quando clico no atalho do carrossel "Seguro Pix" na tela "home"
    Então valido que estou na tela "Seguro Pix"
    Quando clico no botao sair
    Entao estou na tela de Home do Orbi

  @ios02 @and02
  Cenário: [Insurance] - Validar redirecionamento para o site do parceiro apos clicar no botao de contratar
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "user_with_orbi_bank_card" e senha "default_password_cards" e estou na tela Home
    Quando clico no atalho do carrossel "Seguro Pix" na tela "home"
    Então valido que estou na tela "Seguro Pix"
    Entao clico no botao contratar e sou redirecionado para o site do parceiro

  @ios02 @and02
  Esquema do Cenario: [Insurance] - Validar coberturas do "<plano>"
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "user_with_orbi_bank_card" e senha "default_password_cards" e estou na tela Home
    Quando clico no atalho do carrossel "Seguro Pix" na tela "home"
    Então valido que estou na tela "Seguro Pix"
    Quando clico em ver coberturas do card "<plano>"
    Entao valido que estou no Bottom Sheet do "<plano>"
    Quando clico no botao sair do bottom sheet

    Exemplos:
      | plano                 |
      | Plano Básico          |
      | Plano Completo        |
      | Plano Premium         |


  @ios02 @and02
  Esquema do Cenario: [Insurance] - Validar Bottom Sheet da "<assistencias>" no card do Plano Básico
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "user_with_orbi_bank_card" e senha "default_password_cards" e estou na tela Home
    Quando clico no atalho do carrossel "Seguro Pix" na tela "home"
    Então valido que estou na tela "Seguro Pix"
    Entao clico na assistencia "<assistencias>" no card do "Plano Básico"
    Quando sou direcionado para o bottom sheet da assistencia e valido o titulo "<assistencias>"
    Entao clico no botao sair do bottom sheet

    Exemplos:
      | assistencias                  |
      | Assistência Cyber             |
      | Assistência Vítima ao Crime   |
      | Assistência Funeral           |


  @ios02 @and02
  Esquema do Cenario: [Insurance] - Validar Bottom Sheet da "<assistencias>" no card do Plano Completo
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "user_with_orbi_bank_card" e senha "default_password_cards" e estou na tela Home
    Quando clico no atalho do carrossel "Seguro Pix" na tela "home"
    Então valido que estou na tela "Seguro Pix"
    Entao clico na assistencia "<assistencias>" no card do "Plano Completo"
    Quando sou direcionado para o bottom sheet da assistencia e valido o titulo "<assistencias>"
    Entao clico no botao sair do bottom sheet

    Exemplos:
      | assistencias                  |
      | Assistência Cyber             |
      | Assistência Vítima ao Crime   |
      | Assistência Funeral           |

  @ios02 @and02
  Esquema do Cenario: [Insurance] - Validar Bottom Sheet da "<assistencias>" no card do Plano Premium
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "user_with_orbi_bank_card" e senha "default_password_cards" e estou na tela Home
    Quando clico no atalho do carrossel "Seguro Pix" na tela "home"
    Então valido que estou na tela "Seguro Pix"
    Entao clico na assistencia "<assistencias>" no card do "Plano Premium"
    Quando sou direcionado para o bottom sheet da assistencia e valido o titulo "<assistencias>"
    Entao clico no botao sair do bottom sheet

    Exemplos:
      | assistencias                  |
      | Assistência Cyber             |
      | Assistência Vítima ao Crime   |
      | Assistência Funeral           |















