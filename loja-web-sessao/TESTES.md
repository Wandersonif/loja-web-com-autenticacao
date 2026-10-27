# Testes da aplicação

Ambiente: Java 21, Maven, Tomcat 9.0.118 e Chrome 151 e Firefox 156.
A compilação Maven concluiu com BUILD SUCCESS e gerou o WAR.

| Teste | Resultado |
| --- | --- |
| Listagem dos cinco produtos com EL/JSTL | Aprovado |
| CSS e páginas JSP renderizadas pelo Tomcat | Aprovado |
| Adicionar Mouse, Teclado e Monitor | 3 unidades, R$ 1.530,00 |
| Atualizar o carrinho | Itens e total mantidos |
| Navegar para Produtos e retornar | Itens e total mantidos |
| Adicionar Mouse novamente | 4 unidades, R$ 1.610,00 |
| Abrir contexto anônimo no Chrome | Carrinho vazio |
| Adicionar Headset em outra sessão | R$ 180,00, sem alterar a primeira sessão |
| Remover Mouse pelo botão | DELETE /carrinho/itens?id=2; restam R$ 1.450,00 |
| Limpar pelo botão | DELETE /carrinho; carrinho vazio |
| Conferir outra sessão após limpeza | Headset mantido |
| Preservar outros atributos ao limpar | Aprovado em teste dos Servlets |
| POST seguido de redirect | Aprovado |
| ID inválido e produto inexistente | HTTP 400 e HTTP 404 |
| Firefox: adicionar Headset e atualizar | Produto e total mantidos |
| Chrome com Mouse e Firefox com Headset | Carrinhos independentes |
| Limpar Chrome e conferir Firefox | Headset preservado no Firefox |
| Layout em largura de 390 px | Sem rolagem horizontal |

Os testes HTTP foram executados contra o servidor real. Os testes de navegação,
formulários e botões foram executados no Chrome, incluindo contextos com cookies
separados. A preservação de outros atributos foi verificada em teste isolado dos
Servlets; o código de limpeza usa somente removeAttribute("carrinho").

As imagens em evidencias mostram a listagem e o carrinho em tela pequena.
A explicação da independência dos carrinhos está no README.md.

Também foi realizada a comparação entre navegadores reais: Chrome com Mouse
e Firefox com Headset, sem compartilhamento dos produtos. Limpar o carrinho
do Chrome não alterou o carrinho do Firefox.
