package com.example.studio_many_scheduling_actions_service.infrastructure.rabbitmq;

import com.example.studio_many_scheduling_actions_service.application.dto.NotificacaoEmail;
import com.example.studio_many_scheduling_actions_service.application.port.EnvioEmail;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OuvinteNotificacaoEmail {

    private static final Logger log = LoggerFactory.getLogger(OuvinteNotificacaoEmail.class);

    private final EnvioEmail envioEmail;

    public OuvinteNotificacaoEmail(EnvioEmail envioEmail) {
        this.envioEmail = envioEmail;
    }

    @RabbitListener(queues = ConfiguracaoNotificacaoRabbit.FILA_NOTIFICACAO_EMAIL,
            messageConverter = "jsonConverter")
    public void receber(NotificacaoEmail notificacao) {
        log.info("Notificacao de e-mail recebida da fila");
        envioEmail.enviar(notificacao);
    }
}
