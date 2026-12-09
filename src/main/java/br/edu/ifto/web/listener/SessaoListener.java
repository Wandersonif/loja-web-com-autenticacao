package br.edu.ifto.web.listener;

import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

public class SessaoListener implements HttpSessionListener {
    @Override
    public void sessionCreated(HttpSessionEvent evento) {
        contador(evento).incrementAndGet();
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent evento) {
        contador(evento).decrementAndGet();
    }

    private AtomicInteger contador(HttpSessionEvent evento) {
        return (AtomicInteger) evento.getSession().getServletContext().getAttribute("sessoesAtivas");
    }
}
