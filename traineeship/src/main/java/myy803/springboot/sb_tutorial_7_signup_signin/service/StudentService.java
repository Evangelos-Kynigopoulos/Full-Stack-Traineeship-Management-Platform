package myy803.springboot.sb_tutorial_7_signup_signin.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.CompanyRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.StudentRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Traineeship;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;

@Service
public class StudentService {
	
	@Autowired
    UserService userService;
	
	@Autowired
    StudentRepo StudentRepo;
	
	@Autowired
	TraineeshipRepo TraineeshipRepo;
	
	@Autowired
	CompanyRepo CompanyDAO;
	
	@Transactional
	public void saveLogEntry(String username, String content) {
		User user = (User) userService.loadUserByUsername(username);
    	Student student = StudentRepo.findByUser(user);
    	Traineeship traineeship = student.getAssignedTraineeship();
    	traineeship.setLogbook(content);	
		
	}
	
	@Transactional
	public void assignedTraineeship (String username, Model model) {
		User user = (User) userService.loadUserByUsername(username);
    	Student student = StudentRepo.findByUser(user);
    	Traineeship traineeship = student.getAssignedTraineeship();
    	Professor professor = traineeship.getProfessor();
    	String logEntry = traineeship.getLogbook();  
    	model.addAttribute("logEntry", logEntry);
		model.addAttribute("traineeship", traineeship);
		model.addAttribute("professor", professor);
	}
	
	@Transactional
	public void applyTraineeship(String username, int id) {
		User user = (User) userService.loadUserByUsername(username);
		Student student = StudentRepo.findByUser(user);
		Traineeship traineeship = TraineeshipRepo.findById(id);
		student.applyToTraineeship(traineeship);
		student.setApplied(true);
	}
	
	@Transactional
	public void availableTraineeships(String username, Model model) {
		User user = (User) userService.loadUserByUsername(username);
    	Student student = StudentRepo.findByUser(user);
    	List<Traineeship> appliedTraineeships = student.getAppliedTraineeships();
    	List<Traineeship> traineeships = TraineeshipRepo.findByAvailableTrue();  	
    	List<Traineeship> noAppliedTraineeships = noAppliedTraineeships(appliedTraineeships, traineeships);
    	if(traineeships.size() == 0) {
    		noAppliedTraineeships = null;   		
    	}
    	model.addAttribute("traineeships", noAppliedTraineeships);  
		
	}
	
	@Transactional
	public void studentAppliedTraineeships(String username, Model model) {	
		User user = (User) userService.loadUserByUsername(username);
    	Student student = StudentRepo.findByUser(user);
    	List<Traineeship> traineeships = student.getAppliedTraineeships();
    	if(traineeships.size() == 0) {
    		traineeships = null;   		
    	}
    	model.addAttribute("traineeships", traineeships);
	}
	
	public List<Traineeship> noAppliedTraineeships(List<Traineeship> appliedTraineeships, List<Traineeship> traineeships){
		List<Integer> appliedIds = appliedTraineeships.stream().map(Traineeship::getId).collect(Collectors.toList());
		List<Integer> allIds = traineeships.stream().map(Traineeship::getId).collect(Collectors.toList());
		allIds.removeAll(appliedIds);
		appliedTraineeships = TraineeshipRepo.findAllById(allIds);
		return appliedTraineeships;
	}
	
}


