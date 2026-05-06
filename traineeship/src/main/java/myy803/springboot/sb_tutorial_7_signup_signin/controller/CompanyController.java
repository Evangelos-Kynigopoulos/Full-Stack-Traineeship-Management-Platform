package myy803.springboot.sb_tutorial_7_signup_signin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.CompanyRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Company;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Traineeship;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;
import myy803.springboot.sb_tutorial_7_signup_signin.service.UserService;
import myy803.springboot.sb_tutorial_7_signup_signin.service.CompanyService;


@Controller
public class CompanyController {

	@Autowired
    UserService userService;
	
	@Autowired
	CompanyService CompanyService;
	
	@Autowired
	CompanyRepo CompanyRepo;
	
	@Autowired
	TraineeshipRepo TraineeshipRepo;
    
	@RequestMapping("/company/dashboard")
	public String getCompanyHome(Authentication authentication) {
	    // Get the currently authenticated user's username
	    String username = authentication.getName();
	    // Fetch the full User object from your database/service
	    User user = (User) userService.loadUserByUsername(username);
	    
	    if(user.getInfo()) {
	        return "company/dashboard";
	    }
	    return "company/infoloader";
	}
	
	@Transactional
    @RequestMapping("/company/save")
    public String registerCompany(@ModelAttribute("company") Company company, Authentication authentication){
    	String username = authentication.getName();
	    User user = (User) userService.loadUserByUsername(username);
	    user.setInfo();
	    company.setUser(user);
	    CompanyRepo.save(company);
    	return "company/dashboard";
    }
	
	@RequestMapping("/company/evaluation/{id}")
	 public String evaluateTraineeship(Authentication authentication,  @PathVariable int id, @RequestParam("rating") int rating) {
		 CompanyService.evaluateTraineeship(authentication.getName(), id, rating);
		 return "redirect:/company/assigned_traineeships";
	 }
	
	@RequestMapping("/company/new_traineeship")
	public String newTraineeship() {
	    return "company/new_traineeship";
	}
	
	@RequestMapping("/company/available_traineeships")
	public String availableTraineeships(Model model, Authentication authentication) {
		CompanyService.availableTraineeships(authentication.getName(), model);
	    return "company/available_traineeships";
	}
	
	@RequestMapping("/company/assigned_traineeships")
	public String assignedTraineeships(Model model, Authentication authentication) {
		CompanyService.assignedTraineeships(authentication.getName(), model);
	    return "company/assigned_traineeships";
	}
	
	@RequestMapping("/traineeship/new")
	public String saveTraineeship(@ModelAttribute("traineeship") Traineeship traineeship, Model model, Authentication authentication) {
		CompanyService.saveTraineeship(authentication.getName(), traineeship, model);
	    return "company/dashboard";
	}
	
	@RequestMapping("/company/evaluate/")
	public String evaluteTraineeship() {
		
	    return "redirect:/company/dashboard";
	}
	
	
	@RequestMapping("/company/delete_traineeship/{id}")
	public String deleteTraineeship(@PathVariable int id, Authentication authentication) {
		TraineeshipRepo.deleteById(id);
	    return "redirect:/company/available_traineeships";
	}
	
}
