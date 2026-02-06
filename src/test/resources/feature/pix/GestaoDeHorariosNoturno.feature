#language: pt


Funcionalidade: [PIX] - Tela de Ajuda Limites Pix
  Como Cliente Orbi Bank
  Quero gerenciar o horario de inicio noturno das 20h para as 22h ou das 22h para as 20h
  Para poder utilizar os limites transacionais dentro da grade de horario que eu definir.

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app

  @and02 @ios06 @BS564697 @pix @meuslimitespix @smokeandroid @integrationandroid
  Cenario: [Pix] - Solicitar pedido de alteracao de horario noturno para as 22 h
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_1" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo ser direcionado para a funcionalidade meus limites
    E acessar Horario Noturno
    E ver textos sobre Horario noturno
    E devo ver meu novo horario noturno das 22h
    Quando eu confirmar o novo horario
    Entao devo ver texto de pedido de alteracao de horario


  @and02 @ios06 @BS564697 @pix @meuslimitespix @smokeandroid @integrationandroid
  Cenario: [Pix] - Visualizar texto durante analise, apos pedido de alteracao
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_1" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo ser direcionado para a funcionalidade meus limites
    Quando acessar Horario Noturno
    Entao devo visualizar texto durante analise


  @and02 @ios06 @BS564697 @pix @meuslimitespix @smokeandroid @integrationandroid
  Cenario: [Pix] - Solicitar pedido de alteracao de horario noturno para as 20 h
    E que estou logado no app Orbi com usuario "username_pix_limit_transactions_2" e senha "password_pix" e estou na tela Pix
    E eu acessar meus limites
    E devo ser direcionado para a funcionalidade meus limites
    E acessar Horario Noturno
    E ver textos sobre Horario noturno
    E devo ver meu novo horario noturno das 20h
    Quando eu confirmar o novo horario
    Entao devo ver texto de pedido de alteracao de horario
