package com.healthpreservad.service;

import com.healthpreservad.model.Activity;
import com.healthpreservad.model.User;
import com.healthpreservad.repository.ActivityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para ActivityServiceImpl.
 * Demonstra testes para operações CRUD de atividades.
 */
@ExtendWith(MockitoExtension.class)
class ActivityServiceImplTest {

    @Mock
    private ActivityRepository activityRepository;

    @InjectMocks
    private ActivityServiceImpl activityService;

    private User testUser;
    private Activity testActivity;

    @BeforeEach
    void setUp() {
        testUser = new User("test@example.com", "password123");
        testUser.setId(1L);
        
        testActivity = new Activity(testUser, "Corrida", 30, 350);
        testActivity.setId(1L);
    }

    @Test
    void testSaveActivity_Success() {
        // Arrange
        when(activityRepository.save(any(Activity.class))).thenReturn(testActivity);

        // Act
        Activity result = activityService.saveActivity(testActivity);

        // Assert
        assertNotNull(result);
        assertEquals(testActivity.getActivityType(), result.getActivityType());
        assertEquals(testActivity.getDurationMinutes(), result.getDurationMinutes());
        assertEquals(testActivity.getCaloriesBurned(), result.getCaloriesBurned());
        verify(activityRepository).save(testActivity);
    }

    @Test
    void testSaveActivity_NullActivity() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> activityService.saveActivity(null)
        );
        
        assertEquals("Atividade não pode ser nula", exception.getMessage());
        verify(activityRepository, never()).save(any(Activity.class));
    }

    @Test
    void testSaveActivity_NullUser() {
        // Arrange
        testActivity.setUser(null);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> activityService.saveActivity(testActivity)
        );
        
        assertEquals("Usuário é obrigatório para atividade", exception.getMessage());
        verify(activityRepository, never()).save(any(Activity.class));
    }

    @Test
    void testFindActivityById_Success() {
        // Arrange
        when(activityRepository.findById(1L)).thenReturn(Optional.of(testActivity));

        // Act
        Optional<Activity> result = activityService.findActivityById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(testActivity.getId(), result.get().getId());
        assertEquals(testActivity.getActivityType(), result.get().getActivityType());
        verify(activityRepository).findById(1L);
    }

    @Test
    void testFindActivityById_NotFound() {
        // Arrange
        when(activityRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        Optional<Activity> result = activityService.findActivityById(999L);

        // Assert
        assertFalse(result.isPresent());
        verify(activityRepository).findById(999L);
    }

    @Test
    void testFindActivityById_NullId() {
        // Act
        Optional<Activity> result = activityService.findActivityById(null);

        // Assert
        assertFalse(result.isPresent());
        verify(activityRepository, never()).findById(any());
    }

    @Test
    void testFindActivitiesByUser_Success() {
        // Arrange
        Activity activity2 = new Activity(testUser, "Caminhada", 60, 200);
        activity2.setId(2L);
        List<Activity> activities = Arrays.asList(testActivity, activity2);
        when(activityRepository.findByUser(testUser)).thenReturn(activities);

        // Act
        List<Activity> result = activityService.findActivitiesByUser(testUser);

        // Assert
        assertEquals(2, result.size());
        assertEquals(testActivity.getActivityType(), result.get(0).getActivityType());
        assertEquals(activity2.getActivityType(), result.get(1).getActivityType());
        verify(activityRepository).findByUser(testUser);
    }

    @Test
    void testFindActivitiesByUser_NullUser() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> activityService.findActivitiesByUser(null)
        );
        
        assertEquals("Usuário não pode ser nulo", exception.getMessage());
        verify(activityRepository, never()).findByUser(any(User.class));
    }

    @Test
    void testFindActivitiesByUserId_Success() {
        // Arrange
        List<Activity> activities = Arrays.asList(testActivity);
        when(activityRepository.findByUserId(1L)).thenReturn(activities);

        // Act
        List<Activity> result = activityService.findActivitiesByUserId(1L);

        // Assert
        assertEquals(1, result.size());
        assertEquals(testActivity.getActivityType(), result.get(0).getActivityType());
        verify(activityRepository).findByUserId(1L);
    }

    @Test
    void testFindActivitiesByUserId_NullUserId() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> activityService.findActivitiesByUserId(null)
        );
        
        assertEquals("ID do usuário não pode ser nulo", exception.getMessage());
        verify(activityRepository, never()).findByUserId(any());
    }

    @Test
    void testUpdateActivity_Success() {
        // Arrange
        when(activityRepository.findById(1L)).thenReturn(Optional.of(testActivity));
        when(activityRepository.save(any(Activity.class))).thenReturn(testActivity);

        // Act
        Activity result = activityService.updateActivity(testActivity);

        // Assert
        assertNotNull(result);
        assertEquals(testActivity.getActivityType(), result.getActivityType());
        verify(activityRepository).findById(1L);
        verify(activityRepository).save(testActivity);
    }

    @Test
    void testUpdateActivity_NotFound() {
        // Arrange
        when(activityRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> activityService.updateActivity(testActivity)
        );
        
        assertEquals("Atividade não encontrada", exception.getMessage());
        verify(activityRepository).findById(1L);
        verify(activityRepository, never()).save(any(Activity.class));
    }

    @Test
    void testUpdateActivity_NullActivity() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> activityService.updateActivity(null)
        );
        
        assertEquals("Atividade ou ID não podem ser nulos", exception.getMessage());
        verify(activityRepository, never()).findById(any());
        verify(activityRepository, never()).save(any(Activity.class));
    }

    @Test
    void testDeleteActivity() {
        // Act
        activityService.deleteActivity(1L);

        // Assert
        verify(activityRepository).deleteById(1L);
    }

    @Test
    void testDeleteActivity_NullId() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> activityService.deleteActivity(null)
        );
        
        assertEquals("ID não pode ser nulo", exception.getMessage());
        verify(activityRepository, never()).deleteById(any());
    }

    @Test
    void testFindAllActivities() {
        // Arrange
        Activity activity2 = new Activity(testUser, "Natação", 45, 400);
        activity2.setId(2L);
        List<Activity> activities = Arrays.asList(testActivity, activity2);
        when(activityRepository.findAll()).thenReturn(activities);

        // Act
        List<Activity> result = activityService.findAllActivities();

        // Assert
        assertEquals(2, result.size());
        assertEquals(testActivity.getActivityType(), result.get(0).getActivityType());
        assertEquals(activity2.getActivityType(), result.get(1).getActivityType());
        verify(activityRepository).findAll();
    }
}

