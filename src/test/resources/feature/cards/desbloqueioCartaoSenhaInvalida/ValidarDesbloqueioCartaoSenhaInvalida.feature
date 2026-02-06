# language: pt

@homecards
Funcionalidade: [CARDS] - Desbloqueio do Cartao por Senha Invalida

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado que possuo o cartao fisico multiplo bloqueado por tentativa incorreta de senha
    E a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "user_with_orbi_bank_card" e senha "default_password_cards" e estou na tela Home

  @and05 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar Desbloqueio do Cartao por erro de senha - Fluxo Home APP
    Entao valido o aviso na home do app informando que o cartao esta bloqueado por tentativas incorretas de senha
    Quando clico no botao para desbloquear o cartao bloqueado por senha invalida
    Entao valido que a tela informando que o cartao foi bloqueado por tentativas de senha incorreta carregou com sucesso
    Quando na tela informando bloqueio do cartao por senha invalida clico em desbloquear o cartao
    E informo um codigo de token recebido via sms
    E na tela para cadastrar nova senha clico em continuar
    E informo uma nova senha valida
    E confirmo a nova senha valida cadastrada para o cartao
    Entao valido que a tela de cartao desbloqueado com sucesso carregou
    Quando na tela de cartao desbloqueado com sucesso clico em ok
    Entao valido que o carrousel de cartoes esta mostrando esse cartao desbloqueado

  @and05 @ios01 @smokeandroid @smokeios
  Cenario: [Cards] - Validar Desbloqueio do Cartao por erro de senha - Fluxo Home de Cards
    Quando clico no botao do menu Cartoes
    Entao estou na tela de Home de Cartoes
    Entao valido que a tela informando que o cartao foi bloqueado por tentativas de senha incorreta carregou com sucesso
    Quando na tela informando bloqueio do cartao por senha invalida clico em desbloquear o cartao
    E informo um codigo de token recebido via sms
    E na tela para cadastrar nova senha clico em continuar
    E informo uma nova senha valida
    E confirmo a nova senha valida cadastrada para o cartao
    Entao valido que a tela de cartao desbloqueado com sucesso carregou
    Quando na tela de cartao desbloqueado com sucesso clico em ok
    Entao valido que o carrousel de cartoes esta mostrando esse cartao desbloqueado