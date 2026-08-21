package com.iope.controlbuy.controller;

import com.iope.controlbuy.dto.request.EmailUpdatePaswordRequest;
import com.iope.controlbuy.dto.response.LoginResponse;
import com.iope.controlbuy.dto.request.loginRequest;
import com.iope.controlbuy.dto.request.UpdatePasswordRequest;
import com.iope.controlbuy.model.entity.User;
import com.iope.controlbuy.service.EmailService;
import com.iope.controlbuy.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final EmailService emailService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody loginRequest body) {
        return userService.login(body.username(), body.password());
    }

    @PostMapping
    public String createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PostMapping("/password/request-code")
    public String requestAUpdatePassword(@RequestBody EmailUpdatePaswordRequest email) {
        return emailService.sendCode(email.email());
    }

    @PostMapping("/password/update")
    public String updatePassword(@RequestBody UpdatePasswordRequest body) {
        if (!emailService.validateCode(body.email(), body.code()))
            throw new IllegalArgumentException("Código inválido");
        return userService.updatePassword(body.newPassword(), body.email());
    }
}
