package br.edu.ifto.web.listener;

import br.edu.ifto.web.dao.ConnectionFactory;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public class AplicacaoListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent evento) {
        ServletContext contexto = evento.getServletContext();
        String inicio = ZonedDateTime.now(ZoneId.of("America/Sao_Paulo"))
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss z"));
        contexto.setAttribute("inicioAplicacao", inicio);
        contexto.setAttribute("sessoesAtivas", new AtomicInteger());
        try (Connection con = new ConnectionFactory().getConnection()) {
            if (!con.isValid(5)) {
                throw new SQLException("Conexão inválida.");
            }
            contexto.log("Conexão inicial com o PostgreSQL validada.");
        } catch (SQLException | RuntimeException erro) {
            throw new IllegalStateException("Falha ao inicializar a conexão com o PostgreSQL.", erro);
        }
    }
}
