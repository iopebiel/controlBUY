package com.iope.controlbuy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    private final Map<String, String> codeStorage = new ConcurrentHashMap<>();

    public String sendCode(String email) {
        String code = String.format("%06d", new Random().nextInt(999999));
        codeStorage.put(email, code);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Código de verificação: Alterar a senha da sua conta no controlBUY");
        message.setText("Seu código de verificação é: " + code);

        mailSender.send(message);
        log.info("Código de verificação para alterar senha enviado para o email: {}", email);
        return "Código enviado com sucesso!";
    }

    public boolean validateCode(String email, String codeEntered) {
        return codeEntered.equals(codeStorage.get(email));
    }
}

