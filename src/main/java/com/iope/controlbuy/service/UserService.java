package com.iope.controlbuy.service;

import com.iope.controlbuy.dto.response.LoginResponse;
import com.iope.controlbuy.model.entity.User;
import com.iope.controlbuy.model.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponse login(String username, String password) {
        log.info("Tentativa de login do usuário: {}", username);
        User user = this.userRepository.findByUsername(username);
        if (user == null) {
            log.info("Usuário não encontrado: {}", username);
            throw new UsernameNotFoundException("Usuário ou senha inválidos.");
        }
        if (!this.passwordEncoder.matches(password, user.getPassword())) {
            log.info("Senha inválida para o usuário: {}", username);
            throw new BadCredentialsException("Usuário ou senha inválidos.");
        }
        log.info("Login bem-sucedido para o usuário: {}", username);
        String token = jwtService.generateToken(user.getUsername());
        return new LoginResponse(token, user.getUsername());
    }

    public String createUser(User user) {
        User existingUser = this.userRepository.findByEmail(user.getEmail());
        if (existingUser != null) {
            log.info("Já existe usuário para o e-mail: {}", user.getEmail());
            throw new IllegalArgumentException("Usuário já existe.");
        }
        user.setPassword(this.passwordEncoder.encode(user.getPassword()));
        log.info("Criando usuário: {}", user.getUsername());
        return this.userRepository.save(user).getUsername();
    }

    public String updatePassword(String newPassword, String email) {
        User user = this.userRepository.findByEmail(email);
        if (user == null) {
            log.info("Usuário não encontrado: {}", email);
            throw new UsernameNotFoundException("Usuário não encontrado.");
        }
        user.setPassword(this.passwordEncoder.encode(newPassword));
        this.userRepository.save(user);
        log.info("Senha do usuário {} atualizada com sucesso.", user.getUsername());
        return String.format("Senha do usuário %s atualizada com sucesso.", user.getUsername());
    }
}
