#language: pt

@account @remuneratedAccountNotice
Funcionalidade: [ACCOUNT] - Informar nova funcionalidade de Rendimento em Conta
  Como: Renata.
  Quero: ser informada de que, agora, vou rentabilizar o meu dinheiro deixado na conta orbi, de forma simples e pratica.
  Para: usar melhor meu dinheiro, deixando render e utilizando o recurso no momento que desejar.

  Contexto: Logar - Acesso o Orbi com um usuario valido e acesso menu Conta
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que estou logado no app Orbi com usuario "username_account_receipt" e senha "password_account" e estou na tela Home

  @and01 @integrationandroid
  Cenario: [Account] – Validar se ao logar pela segunda vez no app a tela informando o rendimento em conta e apresentada
    E clico no botao Perfil do Usuario na Home
    E clico no botao Sair do App
    E confirmo o logout do Orbi a mensagem "Você sempre poderá entrar novamente."
    Quando informo a senha "password_account" e clico em continuar
    Entao valido que estou na tela informativa de rendimento da conta

    #TODO: Analisar o mesmo cenario para iOS posteriomente. Manualmente esta funcional.