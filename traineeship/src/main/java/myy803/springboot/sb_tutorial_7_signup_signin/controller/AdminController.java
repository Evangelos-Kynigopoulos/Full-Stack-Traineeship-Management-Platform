package myy803.springboot.sb_tutorial_7_signup_signin.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.StudentRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.UserDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.ProfessorRepo;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Traineeship;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;
import myy803.springboot.sb_tutorial_7_signup_signin.service.UserService;
import myy803.springboot.sb_tutorial_7_signup_signin.service.AdminService;

@Controller
public class AdminController {
	
	@Autowired
    UserService userService;
	
	@Autowired
	StudentRepo StudentRepo;
	
	@Autowired
	ProfessorRepo ProfessorRepo;
	
	@Autowired
	TraineeshipRepo TraineeshipDAO;
	
	@Autowired
	AdminService AdminService;
	
    @RequestMapping("/admin/dashboard")
    public String getAdminHome(){
        return "admin/dashboard";
    }
      
    @RequestMapping("/admin/applied_students")
    public String getAppliedStudent(Model model){
    	AdminService.getAppliedStudent(model);
        return "admin/applied_students";
    }

    @RequestMapping("/admin/available_traineeships")
    public String getAvailableTraineeships(Model model){
    	List<Traineeship> traineeships = TraineeshipDAO.findByAvailableTrue();
    	model.addAttribute("traineeships", traineeships); 
        return "admin/available_traineeships";
    }

    @RequestMapping("/admin/inprogress_traineeships")
    public String getInprogressTraineeships(Model model){
    	List<Traineeship> traineeships = TraineeshipDAO.findByAvailableFalse();
    	model.addAttribute("traineeships", traineeships);
        return "admin/inprogress_traineeships";
    }
    
    
    @RequestMapping("/admin/traineeship/{id}")
    public String getTraineeshipApplication(@PathVariable int id, Model model){
    	AdminService.getTraineeshipApplication(id, model);
        return "admin/traineeship";
    }
    
    
    @RequestMapping("/admin/student/{id}")
    public String getStudentApplications(@PathVariable int id, Model model){
    	AdminService.getStudentApplications(id, model);
        return "admin/student";
    }
    
    
    @RequestMapping("/admin/professor/{traineeshipId}")
    public String assignProfessor(@PathVariable int traineeshipId, Model model){
    	AdminService.assignProfessor(traineeshipId, model);
        return "admin/professors";
    }
    
    @Transactional
    @RequestMapping("/admin/assign_professor/{traineeshipId}/{professorId}")
    public String assignProfessor(@PathVariable int traineeshipId, @PathVariable int professorId){
    	AdminService.assignProfessor(traineeshipId, professorId);	
        return "admin/dashboard";
    }
        
    
    @Transactional
    @PostMapping("/admin/assign/{studentId}/{traineeshipId}")
    public String assignStudenToTraineeship(@PathVariable("studentId") int studentId, @PathVariable("traineeshipId") int traineeshipId){
    	AdminService.assignStudenToTraineeship(studentId, traineeshipId); 	
        return "/admin/dashboard";
    }
    

    
    
}
