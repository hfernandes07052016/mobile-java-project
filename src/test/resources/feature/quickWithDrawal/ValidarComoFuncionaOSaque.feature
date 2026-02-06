# language: pt

@saquerapido @howdoitwork
Funcionalidade: [SAQUE_RAPIDO] - Apresentar explicacao de como funciona o Saque Rapido
  Como um cliente Orbi
  Quero saber como o Saque Rapido funciona
  Para que eu possa conhecer o produto e assim contrata-lo

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E  que o cliente que possui conta passe pela tela de boas vindas do app
    E que estou logado no app Orbi com usuario "username_client_with_limit" e senha "mobile_bff_password_SaqueRapido"
    E navego ate o card de emprestimos
    E clico no card de emprestimos

  @and02 @ios01 @smokeandroid @smokeios @howdoitworkios @howdoitworkandroid
  Cenario: [SAQUE_RAPIDO] - Validar navegacao das imagens na tela de 'Como funciona?' o Saque Rapido
    Quando clico no botao Como funciona?
    Entao valido o texto "Você solicita o crédito pelo app e recebe o dinheiro na hora, sem sair de casa"
    Quando clico no botao avancar
    Entao valido o texto "Depois, escolhe quanto precisa e simula as melhores condições disponíveis"
    Quando clico no botao avancar
    Entao valido o texto "Por último, é só inserir a senha do seu cartão e pronto: o valor estará disponível para usar como quiser!"

  @and02 @ios01 @smokeandroid @smokeios @howdoitworkios @howdoitworkandroid
  Cenario: [SAQUE_RAPIDO] - Validar redirecionamento do botao fechar a partir da tela 'Como funciona?'
    E clico no botao Como funciona?
    Quando clico em fechar
    Entao sou direcionado para a home de emprestimos

  @and02 @ios01 @smokeandroid @smokeios @howdoitworkios @howdoitworkandroid
  Cenario: [SAQUE_RAPIDO] - Validar redirecionamento para simulacao de Saque Rapido a partir da tela 'Como funciona?'
    Quando clico no botao Como funciona?
    E navego ate a ultima tela do carrossel
    E clico no botao Entendi
    Entao sou direcionado para a home de emprestimos