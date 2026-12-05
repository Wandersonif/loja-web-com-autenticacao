# Relatório de testes — Loja Web JDBC com autenticação

Data: 05/12/2026.
Ambiente: Java 21, Maven 3.9.9, Tomcat 9, PostgreSQL 16 e Chrome headless.

## Compilação e inicialização

- Maven concluiu com BUILD SUCCESS e gerou o WAR da versão com login.
- Docker Compose iniciou a aplicação com PostgreSQL saudável.
- Um PostgreSQL novo executou os dois scripts e criou as três tabelas,
  os cinco produtos e os dois usuários de demonstração.
- O banco existente recebeu a tabela usuarios sem apagar produtos ou carrinhos.

## Produtos e carrinho

| Verificação | Resultado |
| --- | --- |
| Cinco produtos listados por JDBC e JSP/JSTL | Aprovado |
| Filtro por nome sem diferenciar maiúsculas/minúsculas | Aprovado |
| Tentativa de SQL Injection no filtro | Interpretada como texto |
| Escape HTML no filtro | Aprovado |
| Mouse, Teclado e Monitor | 3 unidades; R$ 1.530,00 |
| Atualizar a página e navegar entre telas | Itens e totais mantidos |
| Mouse adicionado novamente | 4 unidades; R$ 1.610,00 |
| Sessão anônima | Carrinho inicialmente vazio e separado |
| Headset em outra sessão | R$ 180,00, independente do primeiro carrinho |
| Botão Remover | DELETE com query string; saldo R$ 1.450,00 |
| Botão Limpar carrinho | HTTP 204; somente o carrinho atual foi limpo |
| IDs inválidos e produto inexistente | HTTP 400 e HTTP 404 |
| Carrinho em largura de 390 px | Sem rolagem horizontal |

## Login e logout

| Verificação | Resultado |
| --- | --- |
| GET /login e link Entrar | Formulário apresentado |
| Senha incorreta, usuário inexistente e campos vazios | Forward com mensagem genérica |
| Tentativas de SQL Injection no e-mail e na senha | Autenticação recusada |
| E-mail com espaços e maiúsculas | Carlos autenticado corretamente |
| Login correto | Redirect ao início, saudação e botão Sair |
| Produto adicionado antes do login | Carrinho preservado depois de entrar |
| Navegação entre páginas | Login mantido |
| Limpar carrinho | Autenticação preservada |
| Carlos e Ana em sessões separadas | Nomes e carrinhos independentes |
| Botão Sair | Sessão invalidada e carrinho atual removido |
| Logout de Carlos | Autenticação e carrinho de Ana preservados |
| Logout por GET e POST | Ambos funcionaram, como na base anterior |
| JSP em WEB-INF acessada diretamente | HTTP 404 |
| Formulário de login em 390 px | Sem rolagem horizontal |
| Usuário temporário inserido diretamente no banco | Autenticou sem alterar o Java; removido ao fim do teste |
| Reinício somente do PostgreSQL | Login e carrinhos das duas sessões ativas preservados |

Os testes HTTP usaram o servidor e o banco reais. No Chrome foram exercitados
os formulários, links, botões, mensagens, redirecionamentos, sessões isoladas e
as requisições DELETE emitidas por fetch. A verificação de persistência
recuperou carrinhos de R$ 160,00 e R$ 180,00 após reiniciar o PostgreSQL,
com as respectivas saudações de Carlos e Ana ainda presentes.

A inspeção do código confirmou PreparedStatement, fechamento dos recursos
JDBC, ausência de repositórios em memória, de carrinhos na HttpSession,
de scriptlets e de SQL nas JSPs. A sessão guarda a identificação do usuário;
os produtos, usuários e itens de carrinho são consultados no PostgreSQL.

## Evidências

- produtos.png: listagem dinâmica e filtro.
- carrinho-mobile.png: carrinho em tela pequena.
- login.png: formulário de entrada.
- inicio-autenticado.png: saudação de Carlos após autenticação.
- login-mobile.png: formulário de entrada em 390 px.

O Codespaces e sua publicação pública não foram executados nesta validação.
