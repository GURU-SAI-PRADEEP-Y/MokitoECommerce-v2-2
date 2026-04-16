//package com.cts.ecommerce.controller;
//
//import com.cts.ecommerce.model.Role;
//import com.cts.ecommerce.model.User;
//import com.cts.ecommerce.repository.UserRepository;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContext;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.ui.ConcurrentModel;
//import org.springframework.ui.Model;
//
//import java.util.Optional;
//import java.util.Set;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class ProfileControllerUnitTest {
//
//    @Mock private UserRepository userRepository;
//    @InjectMocks private ProfileController controller;
//
//    private Model model;
//    private Authentication authentication;
//    private SecurityContext securityContext;
//    private User user;
//
//    @BeforeEach
//    void setUp() {
//        model = new ConcurrentModel();
//        
//        authentication = mock(Authentication.class);
//        when(authentication.getName()).thenReturn("john@example.com");
//        
//        securityContext = mock(SecurityContext.class);
//        when(securityContext.getAuthentication()).thenReturn(authentication);
//        SecurityContextHolder.setContext(securityContext);
//        
//        user = new User();
//        user.setId(1L);
//        user.setUsername("john");
//        user.setEmail("john@example.com");
//        user.setFirstName("John");
//        user.setLastName("Doe");
//        user.setPhoneNumber("+1234567890");
//        user.setActive(true);
//        user.setRoles(Set.of(Role.ROLE_USER));
//    }
//
//    @AfterEach
//    void cleanup() {
//        SecurityContextHolder.clearContext();
//    }
//
//    @Test
//    void profilePage_returnsProfileView() {
//        // Given
//        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
//
//        // When
//        String view = controller.profilePage(model);
//
//        // Then
//        assertThat(view).isEqualTo("profile");
//        assertThat(model.getAttribute("user")).isEqualTo(user);
//        verify(userRepository).findByEmail("john@example.com");
//    }
//
//    @Test
//    void profilePage_withUserNotFound_throwsException() {
//        // Given
//        when(userRepository.findByEmail("nonexistent@example.com")).thenReturn(Optional.empty());
//        when(authentication.getName()).thenReturn("nonexistent@example.com");
//
//        // When & Then
//        RuntimeException exception = assertThrows(RuntimeException.class,
//            () -> controller.profilePage(model));
//        
//        assertThat(exception.getMessage()).isEqualTo("User not found");
//        verify(userRepository).findByEmail("nonexistent@example.com");
//    }
//
//    @Test
//    void updateProfile_updatesUserAndRedirects() {
//        // Given
//        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
//        when(userRepository.save(any(User.class))).thenReturn(user);
//
//        // When
//        String view = controller.updateProfile("john.updated@example.com", "John Updated", "Doe Updated");
//
//        // Then
//        assertThat(view).isEqualTo("redirect:/profile?updated=true");
//        assertThat(user.getEmail()).isEqualTo("john.updated@example.com");
//        assertThat(user.getFirstName()).isEqualTo("John Updated");
//        assertThat(user.getLastName()).isEqualTo("Doe Updated");
//        verify(userRepository).findByEmail("john@example.com");
//        verify(userRepository).save(user);
//    }
//
//    @Test
//    void updateProfile_withUserNotFound_throwsException() {
//        // Given
//        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.empty());
//
//        // When & Then
//        RuntimeException exception = assertThrows(RuntimeException.class,
//            () -> controller.updateProfile("john.updated@example.com", "John Updated", "Doe Updated"));
//        
//        assertThat(exception.getMessage()).isEqualTo("User not found");
//        verify(userRepository).findByEmail("john@example.com");
//        verify(userRepository, never()).save(any(User.class));
//    }
//
//    @Test
//    void updateProfile_withSameEmail_updatesUser() {
//        // Given
//        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
//        when(userRepository.save(any(User.class))).thenReturn(user);
//
//        // When
//        String view = controller.updateProfile("john@example.com", "John Updated", "Doe Updated");
//
//        // Then
//        assertThat(view).isEqualTo("redirect:/profile?updated=true");
//        assertThat(user.getEmail()).isEqualTo("john@example.com");
//        assertThat(user.getFirstName()).isEqualTo("John Updated");
//        assertThat(user.getLastName()).isEqualTo("Doe Updated");
//        verify(userRepository).findByEmail("john@example.com");
//        verify(userRepository).save(user);
//    }
//
//    @Test
//    void updateProfile_withEmptyFields_updatesUser() {
//        // Given
//        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
//        when(userRepository.save(any(User.class))).thenReturn(user);
//
//        // When
//        String view = controller.updateProfile("john@example.com", "", "");
//
//        // Then
//        assertThat(view).isEqualTo("redirect:/profile?updated=true");
//        assertThat(user.getEmail()).isEqualTo("john@example.com");
//        assertThat(user.getFirstName()).isEqualTo("");
//        assertThat(user.getLastName()).isEqualTo("");
//        verify(userRepository).findByEmail("john@example.com");
//        verify(userRepository).save(user);
//    }
//}
