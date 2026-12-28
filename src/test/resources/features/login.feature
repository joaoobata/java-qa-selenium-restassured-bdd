# language: pt
Funcionalidade: Autenticação no SauceDemo (Java + Selenium + Cucumber BDD)

  Cenário: Login com credenciais válidas exibe catálogo de produtos
    Dado que estou na página de login do SauceDemo
    Quando informo o usuário "standard_user" e a senha "secret_sauce"
    Então devo ser direcionado para o catálogo com título "Products"

  Esquema do Cenário: Tentativas inválidas de autenticação exibem erro adequado
    Dado que estou na página de login do SauceDemo
    Quando informo o usuário "<usuario>" e a senha "<senha>"
    Então devo visualizar a mensagem de erro "<mensagem>"

    Exemplos:
      | usuario         | senha        | mensagem                              |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out. |
      | invalido        | errada       | Username and password do not match    |
