package myy803.springboot.sb_tutorial_7_signup_signin;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.ui.Model;

import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.CompanyRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.StudentRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Company;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Traineeship;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;
import myy803.springboot.sb_tutorial_7_signup_signin.service.CompanyService;
import myy803.springboot.sb_tutorial_7_signup_signin.service.StudentService;
import myy803.springboot.sb_tutorial_7_signup_signin.service.UserService;
import myy803.springboot.sb_tutorial_7_signup_signin.service.AdminService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class ServiceTest {

	@Mock
    private UserService userService;
	
    @Mock
    private TraineeshipRepo traineeshipRepo;
    
    @Mock
    private CompanyRepo companyRepo;
    
    @Mock
    private Model model;

    @Mock
    private StudentService studentService;
    
    @Mock
    private StudentRepo studentRepo;

    @InjectMocks
    private CompanyService companyService; 
    
    @InjectMocks
    private AdminService AdminService; 
    
    @Test
    void evaluateTraineeship_ShouldUpdateRating() {
        
    	int userId = 3;
    	int companyId = 2;
        int traineeshipId = 1;
        int rating = 5;
        String username = "test_username";
        
        User mockUser = new User();
        Company mockCompany = new Company();
        Traineeship mockTraineeship = new Traineeship();
        
        mockUser.setUsername(username);
        mockUser.setId(userId);
        mockTraineeship.setId(traineeshipId);
        mockCompany.setId(companyId);
        
        mockTraineeship.setCompany(mockCompany);
        

        when(traineeshipRepo.findById(traineeshipId)).thenReturn(mockTraineeship);


        companyService.evaluateTraineeship(username, traineeshipId, rating);


        verify(traineeshipRepo).findById(traineeshipId);
        
        assertEquals(rating, mockTraineeship.getCompanyEvalutation());
    }
    
    @Test
    void saveTraineeship_ShouldSaveToDbAndUpdateModel() {
 	
    	int userId = 3;
    	int companyId = 2;
        int traineeshipId = 1;
        int rating = 5;
        String username = "test_username";
        
        User mockUser = new User();
        Company mockCompany = new Company();
        Traineeship mockTraineeship = new Traineeship();
        
        mockUser.setUsername(username);
        mockUser.setId(userId);
        mockCompany.setId(companyId);
        mockCompany.setCompanyName("Test Corp");
        mockCompany.setUser(mockUser);
        mockTraineeship.setId(traineeshipId);
        mockTraineeship.setCompany(mockCompany);
        mockTraineeship.setAvailable(true);
     
        
        when(companyRepo.findByUser(mockUser)).thenReturn(mockCompany);
        when(userService.loadUserByUsername(username)).thenReturn(mockUser);
        when(traineeshipRepo.save(any(Traineeship.class))).thenAnswer(invocation -> {
            Traineeship savedTraineeship = invocation.getArgument(0);
            assertTrue(savedTraineeship.getAvailable());
            assertEquals("Test Corp", savedTraineeship.getCompanyName()); 
            return savedTraineeship; 
        });
        
        companyService.saveTraineeship(username, mockTraineeship, model);

        
        verify(traineeshipRepo).save(mockTraineeship);
        assertTrue(mockTraineeship.getAvailable());
        assertEquals(mockCompany, mockTraineeship.getCompany());
    	assertEquals(mockCompany.getCompanyName(), mockTraineeship.getCompany().getCompanyName()); // Company set
    	verify(model).addAttribute("successMessage", "Traineeship registered successfully!");
    }
    
    //Student tests
    @Test
    void applyTraineeship_ShouldApplyStudentToTraineeship() {
        // Arrange
        String username = "test_student";
        int traineeshipId = 1;
        int studentId = 3;

        User mockUser = new User();
        mockUser.setId(6);
        mockUser.setUsername(username);

        Student mockStudent = new Student();
        mockStudent.setId(studentId);
        mockStudent.setUser(mockUser);
        mockStudent.setApplied(false); // Initial state
        

        Traineeship mockTraineeship = new Traineeship();
        mockTraineeship.setId(traineeshipId);
        mockStudent.applyToTraineeship(mockTraineeship);
        
        // Mock dependencies
        when(userService.loadUserByUsername(username)).thenReturn(mockUser);
        when(studentRepo.findByUser(mockUser)).thenReturn(mockStudent);
        when(traineeshipRepo.findById(traineeshipId)).thenReturn(mockTraineeship);
		
        // Act
        studentService.applyTraineeship(username, traineeshipId);

        
        //verify().loadUserByUsername(username);
        //userDAO.findByUsername(username)
        //verify(userService).loadUserByUsername(username);
        //verify(studentRepo).findByUser(mockUser);
        //verify(traineeshipRepo).findById(traineeshipId);

        assertTrue(mockStudent.getApplied());
        assertEquals(mockStudent.getAppliedTraineeships().get(0).getId(), mockTraineeship.getId());
    }
    
    //----------
    @Test
    void assignStudenToTraineeship_ShouldAssignStudenToTraineeship() {

    	int userId = 3;
    	int studentId = 2;
        int traineeshipId = 1;
        int rating = 5;
        String username = "test_username";
        
        User mockUser = new User();
        Student mockStudent = new Student();
        Traineeship mockTraineeship = new Traineeship();
        
        mockUser.setUsername(username);
        mockUser.setId(userId);
        mockTraineeship.setId(traineeshipId);
        mockStudent.setUser(mockUser);
        mockStudent.setAssigned(false);
        mockStudent.setApplied(true);
        mockStudent.setId(studentId);
    	
    	
		
        when(studentRepo.findById(studentId)).thenReturn(mockStudent);
        when(traineeshipRepo.findById(traineeshipId)).thenReturn(mockTraineeship);
        
        
    	AdminService.assignStudenToTraineeship(studentId, traineeshipId);
    	

        assertTrue(mockStudent.getAssigned());
        assertFalse(mockStudent.getApplied());
        assertEquals(mockStudent.getAssignedTraineeship().getId(), mockTraineeship.getId());
    
    	
    	
    	
    }
	
		

	
    @Test
    void getStudentApplications_ShouldReturnStudentApplications() {

    	int userId = 3;
    	int studentId = 2;
        int traineeshipId = 1;
        int traineeshipId2 = 2;
        int traineeshipId3 = 3;
        int rating = 5;
        String username = "test_username";
        
        User mockUser = new User();
        Student mockStudent = new Student();
        Traineeship mockTraineeship = new Traineeship();
        Traineeship mockTraineeship2 = new Traineeship();
        Traineeship mockTraineeship3 = new Traineeship();
        
        
        mockUser.setUsername(username);
        mockUser.setId(userId);
        mockTraineeship.setId(traineeshipId);
        mockTraineeship2.setId(traineeshipId2);
        mockTraineeship3.setId(traineeshipId3);
        mockStudent.setUser(mockUser);
        mockStudent.setAssigned(false);
        mockStudent.setApplied(true);
        mockStudent.setId(studentId);
        mockStudent.applyToTraineeship(mockTraineeship);
        mockStudent.applyToTraineeship(mockTraineeship2);
    	
        List<Traineeship> mockTraineeships = new ArrayList<>();
        mockTraineeships.add(mockTraineeship);
        mockTraineeships.add(mockTraineeship2);
		
        when(studentRepo.findById(studentId)).thenReturn(mockStudent);
        when(traineeshipRepo.findByAvailableFalse()).thenReturn(mockTraineeships);
        
        
        List<Traineeship> traineeships = AdminService.getStudentApplications(studentId, model);

        
        for (int i = 0; i < mockTraineeships.size(); i++) {
            assertEquals(mockStudent.getAppliedTraineeships().get(i).getId(), traineeships.get(i).getId());
        }
        
    }

	

    
	
	

}