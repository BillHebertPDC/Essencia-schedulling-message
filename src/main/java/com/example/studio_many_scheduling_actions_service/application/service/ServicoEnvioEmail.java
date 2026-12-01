package com.example.studio_many_scheduling_actions_service.application.service;

import com.example.studio_many_scheduling_actions_service.application.dto.NotificacaoEmail;
import com.example.studio_many_scheduling_actions_service.application.port.EnvioEmail;
import com.example.studio_many_scheduling_actions_service.domain.port.NotificadorEmail;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServicoEnvioEmail implements EnvioEmail {

    private static final Logger log = LoggerFactory.getLogger(ServicoEnvioEmail.class);

    private final NotificadorEmail notificadorEmail;

    public ServicoEnvioEmail(NotificadorEmail notificadorEmail) {
        this.notificadorEmail = notificadorEmail;
    }

    @Override
    public void enviar(NotificacaoEmail notificacao) {
        validar(notificacao);

        log.info("Enviando e-mail: destinatario={}, assunto={}",
                mascarar(notificacao.destinatario()), notificacao.assunto());

        notificadorEmail.enviar(notificacao.destinatario(), notificacao.assunto(), notificacao.corpo());
    }

    private void validar(NotificacaoEmail notificacao) {
        if (notificacao == null) {
            throw new IllegalArgumentException("Notificacao nao pode ser nula");
        }
        if (notificacao.destinatario() == null || notificacao.destinatario().isBlank()) {
            throw new IllegalArgumentException("Destinatario e obrigatorio");
        }
        if (notificacao.assunto() == null || notificacao.assunto().isBlank()) {
            throw new IllegalArgumentException("Assunto e obrigatorio");
        }
        if (notificacao.corpo() == null || notificacao.corpo().isBlank()) {
            throw new IllegalArgumentException("Corpo e obrigatorio");
        }
    }

    private String mascarar(String email) {
        int arroba = email.indexOf('@');
        if (arroba <= 0) {
            return "***";
        }
        return email.charAt(0) + "***" + email.substring(arroba);
    }
}
