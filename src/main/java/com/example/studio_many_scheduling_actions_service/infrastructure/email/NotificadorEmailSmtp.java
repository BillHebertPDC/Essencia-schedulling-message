package com.example.studio_many_scheduling_actions_service.infrastructure.email;

import com.example.studio_many_scheduling_actions_service.domain.port.NotificadorEmail;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "email.provider", havingValue = "smtp", matchIfMissing = true)
public class NotificadorEmailSmtp implements NotificadorEmail {

    private static final Logger log = LoggerFactory.getLogger(NotificadorEmailSmtp.class);

    private final JavaMailSender mailSender;

    @Value("${email.from}")
    private String remetente;

    public NotificadorEmailSmtp(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void enviar(String destinatario, String assunto, String corpo) {
        try {
            MimeMessage mensagem = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensagem, true, "UTF-8");
            helper.setFrom(remetente);
            helper.setTo(destinatario);
            helper.setSubject(assunto);
            helper.setText(corpo, EmailHtmlTemplate.envolver(assunto, corpo));
            mailSender.send(mensagem);
            log.info("E-mail enviado via SMTP para {}", mascarar(destinatario));
        } catch (MessagingException | org.springframework.mail.MailException ex) {
            throw new IllegalStateException("Falha ao enviar e-mail para " + mascarar(destinatario), ex);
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
