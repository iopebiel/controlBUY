package com.iope.controlbuy.service;

import com.iope.controlbuy.model.entity.User;
import com.iope.controlbuy.model.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtService jwtService;

    @Test
    public void shouldLoginUserSuccessfully() {
        User user = createUser();
        String rawPassword = user.getPassword();
        user.setPassword("encoded_password");
        when(userRepository.findByUsername(user.getUsername())).thenReturn(user);
        when(passwordEncoder.matches(rawPassword, "encoded_password")).thenReturn(true);
        when(jwtService.generateToken(user.getUsername())).thenReturn("token");

        var response = userService.login(user.getUsername(), rawPassword);
        Assertions.assertEquals("token", response.token());
        Assertions.assertEquals(user.getUsername(), response.username());
    }

    @Test
    public void shouldNotLoginUser() {
        User user = createUser();
        user.setPassword("encoded_password");
        when(userRepository.findByUsername(user.getUsername())).thenReturn(user);
        when(passwordEncoder.matches("123", "encoded_password")).thenReturn(false);

        Assertions.assertThrows(BadCredentialsException.class, () -> userService.login(user.getUsername(), "123"));

        when(userRepository.findByUsername(user.getUsername())).thenReturn(null);

        Assertions.assertThrows(UsernameNotFoundException.class, () -> userService.login(user.getUsername(), "123"));
    }

    @Test
    public void shouldCreateUserSuccessfully() {
        User user = createUser();
        when(userRepository.findByEmail("user@mail.com")).thenReturn(null);
        when(passwordEncoder.encode(user.getPassword())).thenReturn("encoded_password");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        String createdUsername = userService.createUser(user);

        Assertions.assertEquals(user.getUsername(), createdUsername);
    }

    @Test
    public void shouldNotCreateUser() {
        when(userRepository.findByEmail("user@mail.com")).thenReturn(createUser());

        Assertions.assertThrows(IllegalArgumentException.class, () -> userService.createUser(createUser()));
    }

    @Test
    public void shouldUpdatePasswordSuccessfully() {
        User user = createUser();
        when(userRepository.findByEmail("user@mail.com")).thenReturn(user);
        when(passwordEncoder.encode("newPassword")).thenReturn("encoded_new_password");
        when(userRepository.save(any(User.class))).thenReturn(user);

        String message = userService.updatePassword("newPassword", "user@mail.com");

        Assertions.assertEquals("Senha do usuário " + user.getUsername() + " atualizada com sucesso.", message);
    }

    @Test
    public void shouldNotUpdatePassword() {
        when(userRepository.findByEmail("user@mail.com")).thenReturn(null);
        Assertions.assertThrows(UsernameNotFoundException.class, () -> userService.updatePassword("newPassword", "user@mail.com"));
    }

    public User createUser() {
        return User.builder()
                .email("user@mail.com")
                .username("username_test")
                .password("123456")
                .build();
    }

}
