package com.example.convidaja.infrastructure.notificacoes.javamailsender.services;

import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.dtos.NotificacaoDto;
import com.example.convidaja.exceptions.EnvioEmailException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
@Profile("javamailsender")
public class NotificacaoJavaMailSenderImpl implements NotificacaoDataSource {

    private final JavaMailSender javaMailSender;

    @Value("${email.remetente}")
    private String sender;

    public NotificacaoJavaMailSenderImpl(@Autowired(required = false) JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    @Override
    public void enviarNotificacao(NotificacaoDto notificacaoDto) {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        try {
            MimeMessageHelper helper = new MimeMessageHelper(
                    mimeMessage,
                    true,
                    StandardCharsets.UTF_8.name()
            );

            helper.setFrom(sender);
            helper.setTo(notificacaoDto.destinatario());
            helper.setSubject(notificacaoDto.assunto());

            helper.setText(notificacaoDto.mensagem(), true);

            javaMailSender.send(mimeMessage);
        } catch (MessagingException e) {
            throw new EnvioEmailException();
        }

    }
}
