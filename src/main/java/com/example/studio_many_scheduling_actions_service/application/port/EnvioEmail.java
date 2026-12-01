package com.example.studio_many_scheduling_actions_service.application.port;

import com.example.studio_many_scheduling_actions_service.application.dto.NotificacaoEmail;

public interface EnvioEmail {

    void enviar(NotificacaoEmail notificacao);
}
