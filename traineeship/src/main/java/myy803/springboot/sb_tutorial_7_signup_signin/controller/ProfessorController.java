package myy803.springboot.sb_tutorial_7_signup_signin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.service.UserService;
import myy803.springboot.sb_tutorial_7_signup_signin.service.ProfessorService;

@Controller
public class ProfessorController {
	@Autowired
	ProfessorService ProfessorService;
	
	@Autowired
    UserService userService;
	
	@Autowired
	TraineeshipRepo TraineeshipDAO;
    
    @RequestMapping("/professor/dashboard")
	public String getProfessorHome(Authentication authentication) {
	    String username = authentication.getName();
	    User user = (User) userService.loadUserByUsername(username);   
	    if(user.getInfo()) {
	        return "professor/dashboard";
	    }
	    return "professor/infoloader";
	}
    
	@Transactional
    @RequestMapping("/professor/save")
    public String registerProfessor(@ModelAttribute("Professor") Professor professor, Model model, Authentication authentication){
		ProfessorService.registerProfessor(authentication.getName(), professor, model);
    	return "professor/dashboard";
    }
	
	 @RequestMapping("/professor/assigned_traineeships") 
	 public String assignedTraineeships(Authentication authentication, Model model){
		 ProfessorService.assignedTraineeships(authentication.getName(), model);   
		 return "professor/assigned_traineeships";
	 }
	 
	 
	 @RequestMapping("/professor/evaluation/{id}")
	 public String avaluateTraineeship(Authentication authentication,  @PathVariable int id, @RequestParam("rating") int rating) {
		 ProfessorService.avaluateTraineeship(authentication.getName(), id, rating);
		 return "redirect:/professor/assigned_traineeships";
	 }
}
