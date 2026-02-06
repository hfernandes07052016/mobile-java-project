# language: pt

@hangout
Funcionalidade: [ASSISTENTE_VIRTUAL] FAQ dos Produtos Ofertados - Pix varejo
  Como: Vinicius
  Quero: Acessar a FAQ dos produtos ofertados
  Para: tirar minhas duvidas sobre os produtos do pix

  Contexto: Logar - Acesso o Orbi com um usuario ativo e entrar na FAQ para tirar duvidas
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que me autentico no app Orbi utilizando o usuario "68578747003"
    E insiro a senha "010203" e clico em logar
    Quando clico no botao Ajuda na Home
    E clico no botao Abrir assistente virtual na Ajuda
    E envio a mensagem "Tirar uma duvida"

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Posso fazer uma compra usando Pix QR Code - Loja Fisica"
    Quando envio a mensagem "Posso fazer uma compra usando Pix QR Code?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_VAREJO_BUY_USING_QRCODE"
    Quando envio a mensagem "Loja fisica"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_VAREJO_BUY_ABOUT_PAYMENT"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat
    
  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "Posso fazer uma compra usando Pix QR Code - No app"
    Quando envio a mensagem "Posso fazer uma compra usando Pix QR Code?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_VAREJO_BUY_USING_QRCODE"
    Quando envio a mensagem "No app"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_VAREJO_BUY_ABOUT_PAYMENT_APP"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat
    
  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "O que e pagamento por Pix com QRCode"
    Quando envio a mensagem "O que é pagamento por Pix com QRCode?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_VAREJO_PAYMENT"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat

  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo da FAQ sobre "O QR Code para pagamento do Pix esta dando erro"
    Quando envio a mensagem "O QR Code para pagamento do Pix está dando erro. E agora?"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_PIX_VAREJO_PAYMENT_ERROR"
    Quando envio a mensagem "Nao, obrigado"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_AGREEING"
    Quando envio a mensagem "Sim, era isso!"
    Entao verifico as respostas do cliente "Edson" com "MESSAGE_FAQ_ORBI_HELP_CLOSURE"
    Quando envio a mensagem "Nao, era só isso."
    Entao valido o encerramento do chat