# language: pt

@hangout
Funcionalidade: [ASSISTENTE_VIRTUAL] 2 interação do cliente no Bot -  cadastro de chaves Pix
  Como: Vinicius
  Quero: Informacoes
  Para: Possa obter ajuda para erros - duvidas - sugestoes

  Contexto: Logar - Acesso o Orbi com um usuario
    Dado a cliente esteja a primeira tela de boas vindas do App e clique em Pular
    E que possuo conta e passo pela tela de boas vindas
    E que me autentico no app Orbi utilizando o usuario "21428143874"
    E insiro a senha "751359" e clico em logar

  @and02 @integrationandroid
  Cenario: [Hangout]-  Fluxo no Chatbot caso o usuario nao tenha chave pix
    E estou na tela de Home do Orbi
    E clico no botao Ajuda na Home
    E estou na tela de Ajuda da Home
    Quando clico no botao Abrir assistente virtual na Ajuda
    Entao verifico as respostas do cliente "Vinicius" com "MESSAGE_CARDS_REGISTER_PIX"


  @and02 @integrationandroid
  Cenario: [Hangout] - Fluxo no Chatbot caso o usuario tenha chave pix
    E estou na tela de Home do Orbi
    E clico no botao Ajuda na Home
    E estou na tela de Ajuda da Home
    Quando clico no botao Abrir assistente virtual na Ajuda
    Entao verifico as respostas do cliente "Vinicius" com "MESSAGE_WELLCOME"