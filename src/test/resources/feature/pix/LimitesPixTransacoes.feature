#language: pt


Funcionalidade: [PIX] - Meus limites Pix de transacoes
  Como: Renata
  Quero: Diminuir e Aumentar meu limite
  Para: para realizar transferencias diarias

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app

  @and01 @pix @ios07 @BS579357 @smokeandroid @smokeios
  Cenario: [Pix] - Validar pedido de alteracao de limite de transacoes diurno
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_1" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo ser direcionado para a funcionalidade meus limites
    E devo ver as mensagens sobre limites
    E devo acessar limites de transacoes
    E devo ver titulo limites de transacoes
    E devo ver texto sobre limites de transacoes
    E eu diminuir o limite diurno
    E devo ver o limite diurno atualizado
    Quando eu aumentar o limite diurno
    E ver textos sobre a modal
    E devo confirmar o aumento do limite
    Entao devo validar pedido de alteracao de limite

  @and02 @pix @ios07 @BS579357 @meuslimitespix @smokeandroid @smokeios
  Cenario: [Pix] - Validar pedido de alteracao de limite de transacoes noturno
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_2" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo acessar limites de transacoes
    E diminuir o limite noturno
    E devo ver o limite noturno atualizado
    Quando eu aumentar o limite noturno
    E ver textos sobre a modal
    E devo confirmar o aumento do limite
    Entao devo validar pedido de alteracao de limite

  @and02 @pix @ios07 @BS579357 @meuslimitespix @smokeandroid @smokeios
  Cenario: [Pix] - Validar pedido de alteracao de limite de transacoes diurno e noturno
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_3" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo acessar limites de transacoes
    E devo ver titulo limites de transacoes
    E devo ver texto sobre limites de transacoes
    E diminuir o limite diurno e noturno
    E devo ver os limites diurno e noturno atualizados
    Quando eu aumentar o limite diurno e noturno
    E ver textos sobre a modal
    E devo confirmar o aumento do limite
    Entao devo validar pedido de alteracao de limite

  @and02 @pix @ios07 @meuslimitespix @smokeandroid @smokeios
  Cenario: [Pix] - Validar pedido de alteracao de limites utilizando os botoes
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_1" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo acessar limites de transacoes
    E devo ver titulo limites de transacoes
    E devo ver os botoes de diminuir
    E devo ver os limites atualizados
    Quando acionar os botoes de aumentar
    Entao devo ver a confirmacao do pedido de alteracao
    E devo confirmar o aumento do limite
    E devo validar pedido de alteracao de limite