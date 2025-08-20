package com.healthpreservad.controller;

import com.healthpreservad.model.User;
import com.healthpreservad.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para AuthController.
 * Demonstra testes para operações de autenticação.
 */
@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private Model model;

    @Mock
    private BindingResult bindingResult;

    @Mock
    private RedirectAttributes redirectAttributes;

    @InjectMocks
    private AuthController authController;

    private MockHttpSession session;
    private User testUser;

    @BeforeEach
    void setUp() {
        session = new MockHttpSession();
        testUser = new User("test@example.com", "password123");
        testUser.setId(1L);
    }

    @Test
    void testShowLoginPage() {
        // Act
        String viewName = authController.showLoginPage(model);

        // Assert
        assertEquals("login", viewName);
        verify(model).addAttribute(eq("user"), any(User.class));
    }

    @Test
    void testShowLogin() {
        // Act
        String viewName = authController.showLogin(model);

        // Assert
        assertEquals("login", viewName);
        verify(model).addAttribute(eq("user"), any(User.class));
    }

    @Test
    void testProcessLogin_Success() {
        // Arrange
        when(userService.authenticateUser("test@example.com", "password123"))
            .thenReturn(Optional.of(testUser));

        // Act
        String result = authController.processLogin(
            "test@example.com", 
            "password123", 
            session, 
            redirectAttributes
        );

        // Assert
        assertEquals("redirect:/dashboard", result);
        assertEquals(testUser, session.getAttribute("loggedUser"));
        verify(userService).authenticateUser("test@example.com", "password123");
    }

    @Test
    void testProcessLogin_InvalidCredentials() {
        // Arrange
        when(userService.authenticateUser("test@example.com", "wrongpassword"))
            .thenReturn(Optional.empty());

        // Act
        String result = authController.processLogin(
            "test@example.com", 
            "wrongpassword", 
            session, 
            redirectAttributes
        );

        // Assert
        assertEquals("redirect:/login", result);
        assertNull(session.getAttribute("loggedUser"));
        verify(userService).authenticateUser("test@example.com", "wrongpassword");
        verify(redirectAttributes).addFlashAttribute("error", "Email ou senha inválidos");
    }

    @Test
    void testProcessRegister_Success() {
        // Arrange
        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.registerUser(any(User.class))).thenReturn(testUser);

        // Act
        String result = authController.processRegister(
            testUser, 
            bindingResult, 
            redirectAttributes, 
            model
        );

        // Assert
        assertEquals("redirect:/login", result);
        verify(userService).registerUser(testUser);
        verify(redirectAttributes).addFlashAttribute("success", "Usuário registrado com sucesso! Faça login.");
    }

    @Test
    void testProcessRegister_ValidationErrors() {
        // Arrange
        when(bindingResult.hasErrors()).thenReturn(true);

        // Act
        String result = authController.processRegister(
            testUser, 
            bindingResult, 
            redirectAttributes, 
            model
        );

        // Assert
        assertEquals("login", result);
        verify(model).addAttribute("user", testUser);
        verify(userService, never()).registerUser(any(User.class));
    }

    @Test
    void testProcessRegister_EmailAlreadyExists() {
        // Arrange
        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.registerUser(any(User.class)))
            .thenThrow(new IllegalArgumentException("Email já está em uso"));

        // Act
        String result = authController.processRegister(
            testUser, 
            bindingResult, 
            redirectAttributes, 
            model
        );

        // Assert
        assertEquals("redirect:/login", result);
        verify(userService).registerUser(testUser);
        verify(redirectAttributes).addFlashAttribute("error", "Email já está em uso");
    }

    @Test
    void testLogout() {
        // Arrange
        session.setAttribute("loggedUser", testUser);

        // Act
        String result = authController.logout(session, redirectAttributes);

        // Assert
        assertEquals("redirect:/login", result);
        assertTrue(session.isInvalid());
        verify(redirectAttributes).addFlashAttribute("success", "Logout realizado com sucesso!");
    }
}

