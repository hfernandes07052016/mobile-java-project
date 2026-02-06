# language: pt

@hangout
Funcionalidade: [ASSISTENTE_VIRTUAL] FAQ dos Produtos Ofertados
  Como: Vinicius
  Quero: Acessar a FAQ dos produtos ofertados
  Para: tirar minhas duvidas sobre os produtos

  Contexto: Logar - Acesso o Orbi com um usuario ativo e entrar na FAQ para tirar duvidas
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que me autentico no app Orbi utilizando o usuario "68578747003"
    E insiro a senha "010203" e clico em logar
    Quando clico no botao Ajuda na Home
    E clico no botao Abrir assistente virtual na Ajuda
    E envio a mensagem "Tirar uma duvida"

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "O que e pix?"
    Quando envio a mensagem "O que e pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_HOW_IS_PIX"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "O que sao chaves pix?"
    Quando envio a mensagem "O que são chaves pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_WHAT_ARE_PIX_KEYS"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "O que e chave aleatoria?"
    Quando envio a mensagem "O que é chave aleatoria?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_WHAT_IS_RANDOM_KEY"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Mesma chave pix em mais de um banco"
    Quando envio a mensagem "Posso ter a mesma chave pix em mais de um banco?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_PIX_KEY_MORE_THAN_BANK"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Como criar uma chave PIX"
    Quando envio a mensagem "Como criar uma chave pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_CREATE_KEY"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Como fazer um PIX usando chave"
    Quando envio a mensagem "Como fazer um Pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_MAKE_TRANSFER_PIX"
    Quando envio a mensagem "Uma chave pix"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_MAKE_TRANSFER_PIX_KEY"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Como fazer um PIX usando QRCODE"
    Quando envio a mensagem "Como fazer um Pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_MAKE_TRANSFER_PIX"
    Quando envio a mensagem "Um QR Code"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_MAKE_TRANSFER_PIX_QRCODE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Como fazer um PIX usando QRCODE"
    Quando envio a mensagem "Como fazer um Pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_MAKE_TRANSFER_PIX"
    Quando envio a mensagem "Dados da Conta"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_MAKE_TRANSFER_PIX_DADOSCONTA"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Solicitar a portabilidade de uma chave PIX"
    Quando envio a mensagem "Como solicitar a portabilidade de uma chave pix"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_REQUEST_PORTABILITY"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "obrigacao de cadastrar chave PIX"
    Quando envio a mensagem "É obrigatório cadastrar as chaves no Pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_MANDATORY_REGISTER_KEY"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Utilizacao do cartao virtual"
    Quando envio a mensagem "Posso utilizar o cartao virtual em lojas fisicas?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_CARD_FISICAL"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Consultar limites no PIX"
    Quando envio a mensagem "Como faço para consultar os meus limites Pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_CONSULT_PIX_LIMIT"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Alterar os limites do Pix"
    Quando envio a mensagem "Posso alterar os meus limites Pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_CHANGE_PIX_LIMIT"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Devolucao PIX"
    Quando envio a mensagem "Como devolver um pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_RETURN_PIX"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Meios de fazer transferencia PIX"
    Quando envio a mensagem "Posso fazer um Pix com as informações bancárias do destinatário?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_INFO_BANCARIOS_DEST"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Pagamento com o PIX"
    Quando envio a mensagem "Como pagar com Pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_HOW_PAY_PIX"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Excluir chave PIX"
    Quando envio a mensagem "Como excluir uma chave pix?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_HOW_DELETE_KEY_PIX"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "movimentacoes desconhecidas debito"
    Quando envio a mensagem "Nao reconheco um debito PIX em minha conta"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_NOT_RECOGNIZE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "movimentacoes desconhecidas credito"
    Quando envio a mensagem "Nao reconheco um credito PIX em minha conta"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_NOT_RECOGNIZE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "movimentacao duplicada - Recebimento"
    Quando envio a mensagem "Débito ou crédito do PIX duplicado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_DUPLICITY"
    Quando envio a mensagem "Recebimento duplicado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_DUPLICITY_RECEIVED"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "movimentacao duplicada - Desconto"
    Quando envio a mensagem "Débito ou crédito do PIX duplicado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_DUPLICITY"
    Quando envio a mensagem "Desconto duplicado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_DUPLICITY_RECEIVED"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat
   
  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes desconhecidas"
    Quando envio a mensagem "Não reconheço minha conta"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_RECOGNIZE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat
    
  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes erradas - Valor menor"
    Quando envio a mensagem "Pix errado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MOVEMENTS_WRONG"
    Quando envio a mensagem "Fiz um Pix de valor menor do que gostaria"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_WRONG_MINOR_VALUE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes erradas - Valor maior"
    Quando envio a mensagem "Pix errado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MOVEMENTS_WRONG"
    Quando envio a mensagem "Fiz um Pix de valor maior do que gostaria"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_WRONG_GREATER_VALUE"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes erradas - Destinatario errado - Orbi Bank"
    Quando envio a mensagem "Pix errado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MOVEMENTS_WRONG"
    Quando envio a mensagem "Fiz um Pix e o destinatário está errado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_WRONG_RECIPIENT"
    Quando envio a mensagem "Conta do orbi Bank"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_WRONG_RECIPIENT_ORBIBANK"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes erradas - Destinatario errado - Outro banco"
    Quando envio a mensagem "Pix errado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MOVEMENTS_WRONG"
    Quando envio a mensagem "Fiz um Pix e o destinatário está errado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_WRONG_RECIPIENT"
    Quando envio a mensagem "Outro banco"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_WRONG_RECIPIENT_OTHERBANK"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes erradas - Destinatario errado - Desconhecido"
    Quando envio a mensagem "Pix errado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MOVEMENTS_WRONG"
    Quando envio a mensagem "Fiz um Pix e o destinatário está errado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_WRONG_RECIPIENT"
    Quando envio a mensagem "Nao sei"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_WRONG_RECIPIENT_UNKNOWN"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes erradas - Devolver valor"
    Quando envio a mensagem "Pix errado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MOVEMENTS_WRONG"
    Quando envio a mensagem "Quero devolver um Pix que recebi"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_WRONG_GIVE_BACK"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes com problema - Pagamento de compras"
    Quando envio a mensagem "Pix com problema"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MOVEMENTS_WRONG"
    Quando envio a mensagem "Pagamento compras"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_PROBLEMS_PAY"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes com problema - Baixa boleto"
    Quando envio a mensagem "Pix com problema"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MOVEMENTS_WRONG"
    Quando envio a mensagem "Boleto pago utilizando o Pix que não dá baixa"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_PROBLEMS_TICKET"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Movimentacoes com problema - Devolver valor"
    Quando envio a mensagem "Pix com problema"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_MOVEMENTS_WRONG"
    Quando envio a mensagem "Erro ao fazer um Pix"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_PROBLEMS_ERROR"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Não, era só isso."
    Entao valido o encerramento do chat