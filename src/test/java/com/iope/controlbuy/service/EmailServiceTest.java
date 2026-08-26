package com.iope.controlbuy.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;
import java.util.Map;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @InjectMocks
    private EmailService emailService;

    @Test
    public void shouldReturnTrueValidateCode() {
        codeStorage().put("user@mail.com", "123456");
        Assertions.assertTrue(() -> emailService.validateCode("user@mail.com", "123456"));
    }

    @Test
    public void shouldReturnFalseValidateCode() {
        codeStorage().remove("user@mail.com");
        Assertions.assertFalse(() -> emailService.validateCode("user@mail.com", "123456"));

        codeStorage().put("user@mail.com", "654321");
        Assertions.assertFalse(() -> emailService.validateCode("user@mail.com", "123456"));
    }

    @SuppressWarnings("unchecked")
    private Map<String, String> codeStorage() {
        try {
            Field field = EmailService.class.getDeclaredField("codeStorage");
            field.setAccessible(true);
            return (Map<String, String>) field.get(emailService);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
