package com.example.studio_many_scheduling_actions_service.infrastructure.email;

import com.example.studio_many_scheduling_actions_service.domain.port.NotificadorEmail;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "email.provider", havingValue = "noop", matchIfMissing = false)
public class NotificadorEmailNoOp implements NotificadorEmail {

    private static final Logger log = LoggerFactory.getLogger(NotificadorEmailNoOp.class);

    @Override
    public void enviar(String destinatario, String assunto, String corpo) {
        log.info("NoOp: e-mail pronto para envio - destinatario={}, assunto={}, corpo={}",
                mascarar(destinatario), assunto, corpo);
    }

    private String mascarar(String email) {
        int arroba = email.indexOf('@');
        if (arroba <= 0) {
            return "***";
        }
        return email.charAt(0) + "***" + email.substring(arroba);
    }
}
