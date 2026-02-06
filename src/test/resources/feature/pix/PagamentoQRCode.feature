#language: pt


Funcionalidade: [PIX] Pagemento de QRCode
  Como: Um usuario
  Quero: Realizar um pagamento utilizando QRCode pix
  Para: Facilitar o processo de pagamento de forma rapida e segura

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_pix_qr_payment" e senha "password_pix" e estou na tela Pix


  @and01 @ios07 @pix @smokeandroid @integrationandroid @smokeios @BS574604
  Cenario: [PIX] - Realizar pagamento QRCode com codigo EMV invalido
    E clico em Pix copia e cola
    E digito o codigo do QR code com um valor invalido
    Quando clico no botao "Continuar" para pagar o QRCode
    Entao a mensagem de codigo invalido e exibida

  @and01 @ios07 @pix @smokeandroid @integrationandroid @smokeios @BS579836
  Cenario: [PIX] - Realizar pagamento QRCode com codigo EMV valido
    E clico em Pix copia e cola
    E digito o codigo do QR code com um valor valido
    E clico no botao "Continuar" para pagar o QRCode
    E a mensagem de codigo valida e exibida
    Quando eu confirmo o pagamento QRCode
    Entao devo validar titulo o sucesso do pagamento



