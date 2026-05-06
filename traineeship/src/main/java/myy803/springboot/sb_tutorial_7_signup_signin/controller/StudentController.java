																																																																																																																																																																																																																																															package myy803.springboot.sb_tutorial_7_signup_signin.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.StudentRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.CompanyRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Traineeship;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;
import myy803.springboot.sb_tutorial_7_signup_signin.service.UserService;
import myy803.springboot.sb_tutorial_7_signup_signin.service.StudentService;


@Controller
public class StudentController {
	@Autowired
	StudentService StudentService;
	
	@Autowired
    UserService userService;
	
	@Autowired
    StudentRepo StudentDAO;
	
	@Autowired
	TraineeshipRepo TraineeshipDAO;
	
	@Autowired
	CompanyRepo CompanyDAO;

	@RequestMapping("/student/dashboard")
	public String getUserHome(Authentication authentication, Model model) {
	    // Get the currently authenticated user's username
	    String username = authentication.getName();
	    User user = (User) userService.loadUserByUsername(username);
	    Student student = StudentDAO.findByUser(user);
	    model.addAttribute("student", student);  
	    
	    if(user.getInfo()) {
	    	
	        return "student/dashboard";
	    }
	    return "student/infoloader";
	}	
	    
	@Transactional
    @RequestMapping("/student/save")
    public String registerStudent(@ModelAttribute("student") Student student, Model model, Authentication authentication){
    	String username = authentication.getName();
	    User user = (User) userService.loadUserByUsername(username);
	    user.setInfo();
	    student.setUser(user);
	    StudentDAO.save(student);
    	return "student/dashboard";
    }
	
	@RequestMapping("/student/available_traineeships")
	public String studentAvailableTraineeships(Authentication authentication, Model model) {
		StudentService.availableTraineeships(authentication.getName(), model);
		return "student/available_traineeships";
	}
	

	@RequestMapping("/student/applied_traineeships")
	public String studentAppliedTraineeships(Authentication authentication, Model model) {
		StudentService.studentAppliedTraineeships(authentication.getName(), model);
    	return "student/applied_traineeships";
	}
	
	@RequestMapping("/student/assigned_traineeship")
	public String studentAssignedTraineeship(Authentication authentication, Model model) {
		StudentService.assignedTraineeship(authentication.getName(), model);    	
		return "student/assigned_traineeship";
	}
	
	@Transactional
	@PostMapping("/student/savelog")
	public String saveLogEntry(@RequestParam("content") String content, Authentication authentication){
		StudentService.saveLogEntry(authentication.getName(), content);
		return "redirect:/student/assigned_traineeship";
	}
	
	
	@Transactional
	@RequestMapping("traineeships/apply/{id}")
	public String applyTraineeship(Authentication authentication, @PathVariable int id) {
		StudentService.applyTraineeship(authentication.getName(), id);
		return "redirect:/student/available_traineeships";
	}
	

}
