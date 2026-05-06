package myy803.springboot.sb_tutorial_7_signup_signin.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.ProfessorRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Traineeship;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;

@Service
public class ProfessorService {
	@Autowired
	ProfessorRepo ProfessorRepo;
	
	@Autowired
	TraineeshipRepo TraineeshipRepo;
	
	@Autowired
	UserService userService;
	
	@Transactional
	public void registerProfessor(String username, Professor professor, Model model){
		User user = (User) userService.loadUserByUsername(username);
	    user.setInfo();
	    professor.setUser(user);
	    ProfessorRepo.save(professor);
		return;
	}
	
	@Transactional
	public void assignedTraineeships(String username, Model model) {		
		 User user = (User) userService.loadUserByUsername(username);
	     Professor professor = ProfessorRepo.findByUser(user);
	     List<Traineeship> traineeships = TraineeshipRepo.findByProfessor(professor);
		 model.addAttribute("traineeships", traineeships);  
	}

	@Transactional
	public void avaluateTraineeship(String username, int id, int rating) {
		Traineeship traineeship = TraineeshipRepo.findById(id);
		traineeship.setProfessorEvalutation(rating);
	}
}
