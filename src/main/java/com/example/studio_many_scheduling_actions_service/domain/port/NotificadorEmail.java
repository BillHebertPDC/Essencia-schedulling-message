package com.example.studio_many_scheduling_actions_service.domain.port;

public interface NotificadorEmail {

    void enviar(String destinatario, String assunto, String corpo);
}
