# language: pt

@home
Funcionalidade: [HOME] - Consultar tela de Termos e condicoes do Orbi Bank
  Como: Cliente
  Quero: Acessar os termos e condições
  Para: Validar todos os termos

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que o cliente que possui conta passe pela tela de boas vindas do app
    E que me autentico no app Orbi utilizando o usuario "21428143874"
    E insiro a senha "751359" e clico em logar

  @and02 @ios05
  Cenario: [Home] - Validar link de acesso Termos e condicoes
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    Quando clico em termos e condicoes no meu orbi
    Entao valido que estou na tela de termos e condicoes
    E valido o primeiro titulo da lista "Termo de Condições de Uso da Conta" e apresentado em tela
    E valido o segundo titulo da lista "Política de Privacidade e de Proteção de Dados Pessoais" e apresentado em tela
    E valido o terceiro titulo da lista "Termos de Condições de uso do App Orbi Bank" e apresentado em tela

  @and02 @ios05
  Esquema do Cenario: [Home] - Validar titulo "<titulo>" e o seu conteudo
    Dado estou na tela de Home do Orbi
    E clico no botao Perfil do Usuario na Home
    E estou na tela de Meu Orbi da Home
    Quando clico em termos e condicoes no meu orbi
    Entao valido que estou na tela de termos e condicoes
    Quando clico no titulo "<titulo>" da lista de Termos e Condicoes
    Entao devo ser redirecionado para a proxima tela e validar texto do termo "<titulo>"

    Exemplos:
      | titulo                                                    |
      | Termo de Condições de Uso da Conta                        |
      | Política de Privacidade e de Proteção de Dados Pessoais   |
      | Termos de Condições de uso do App Orbi Bank               |