package myy803.springboot.sb_tutorial_7_signup_signin.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;


import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.CompanyRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Company;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Traineeship;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;

@Service
public class CompanyService {
	
	@Autowired
    UserService userService;
	
	@Autowired
	CompanyRepo CompanyRepo;
	
	@Autowired
	TraineeshipRepo TraineeshipRepo;
	
	@Transactional
	public void assignedTraineeships(String username, Model model) {
		 User user = (User) userService.loadUserByUsername(username);
		 Company company = CompanyRepo.findByUser(user);
		 List<Traineeship> traineeships = TraineeshipRepo.findByCompanyAndStudentIsNotNull(company);
		 model.addAttribute("traineeships", traineeships);
		
	}
	
	@Transactional
	public void evaluateTraineeship(String username, int id, int rating) {
		Traineeship traineeship = TraineeshipRepo.findById(id);
		traineeship.setCompanyEvalutation(rating);
	}
	
	@Transactional
	public void saveTraineeship(String username, Traineeship traineeship, Model model) {
	    User user = (User) userService.loadUserByUsername(username);
	    Company company = CompanyRepo.findByUser(user);
		traineeship.setCompany(company);
		traineeship.setAvailable(true);
		traineeship.setCompanyName(company.getCompanyName());
		TraineeshipRepo.save(traineeship);
		model.addAttribute("successMessage", "Traineeship registered successfully!");
	}
	
	@Transactional
	public void availableTraineeships(String username, Model model) {
	    User user = (User) userService.loadUserByUsername(username);
	    Company company = CompanyRepo.findByUser(user);
		List<Traineeship> traineeshipList = TraineeshipRepo.findByAvailableAndCompany(true, company);
		model.addAttribute("traineeships", traineeshipList);
		model.addAttribute("companyName", company.getCompanyName());
	}

	
}
