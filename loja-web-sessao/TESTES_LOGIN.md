# Roteiro de testes — Login com HttpSession

Os passos abaixo são um **roteiro de testes manuais**. Não representam
testes de navegador executados nesta entrega.

1. Acessar `/`: deve aparecer o botão **Entrar**.
2. Acessar `/login` (GET): deve aparecer o formulário sem erro inicial.
3. Tentar `carlos@loja.com` com senha incorreta: mensagem
   **E-mail ou senha inválida.** e formulário novamente (forward).
4. Tentar `carlos@loja.com` com `123456`: deve redirecionar a `/` e
   exibir **Olá, Carlos Lima!** e o botão **Sair**.
5. Navegar para `/produtos` e `/carrinho`, depois voltar a `/`:
   o nome deve continuar aparecendo.
6. Adicionar um produto ao carrinho, retornar a `/` e conferir o login:
   ambos os dados devem persistir na mesma sessão.
7. Limpar o carrinho com DELETE: o usuário deve continuar autenticado.
8. Clicar em **Sair**: a sessão deve ser invalidada, redirecionar a `/`
   e voltar a exibir **Entrar**.
9. Voltar a `/carrinho`: o carrinho anterior não deve persistir após logout.
10. Em uma janela anônima, sem cookies da anterior, acessar `/`:
    deve mostrar **Entrar**.
11. Acessar `/WEB-INF/views/login.jsp` diretamente: o Tomcat deve
    impedir o acesso direto ao JSP.
12. Em contextos separados, testar tanto `/loja-web-sessao/login` quanto,
    se implantado como ROOT, `/login`.

## Verificação de integração

Execute `mvn clean package` em ambiente com Maven, e confirme que
o Tomcat 10.1/11 abre as páginas sem erros de Servlet ou JSTL.
