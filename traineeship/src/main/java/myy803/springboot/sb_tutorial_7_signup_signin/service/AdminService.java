package myy803.springboot.sb_tutorial_7_signup_signin.service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.StudentRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.ProfessorRepo;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Traineeship;

@Service
public class AdminService {
	
	
	@Autowired
	StudentRepo StudentRepo;
	
	@Autowired
	TraineeshipRepo TraineeshipRepo;
	
	@Autowired
	ProfessorRepo ProfessorRepo;
	
	@Transactional
	public void getAppliedStudent(Model model) {
		List<Student> students = StudentRepo.findByAppliedTrue();
    	List<Traineeship> traineeships = TraineeshipRepo.findAll();
    	model.addAttribute("students", students); 
    	model.addAttribute("traineeships", traineeships);
	}
	
	
	@Transactional
	public void assignStudenToTraineeship(int studentId, int traineeshipId) {
		Student student = StudentRepo.findById(studentId);
		student.setAssigned(true);   	
		student.setApplied(false);
		Traineeship traineeship = TraineeshipRepo.findById(traineeshipId);
		student.setAssignedTraineeship(traineeship);
		traineeship.setAvailable(false);
		traineeship.setStudent(student);
	}
	
	@Transactional
	public List<Traineeship> getStudentApplications(int studentId, Model model) {
		Student student = StudentRepo.findById(studentId);
	    List<Traineeship> traineeships = student.getAppliedTraineeships();
	    List<Traineeship> assignedTraineeships = TraineeshipRepo.findByAvailableFalse();
	    traineeships = noAssignedTraineeships(assignedTraineeships, traineeships);
    	model.addAttribute("student", student);
    	model.addAttribute("traineeships", traineeships);
    	return traineeships;
		
	}
	
	@Transactional
	public void getTraineeshipApplication(int traineeshipId, Model model) {
    	List<Student> students = StudentRepo.findApplicantsByTraineeshipId(traineeshipId);
    	List<Student> assignedStudents = StudentRepo.findByAssignedTrue();
    	students = noAssignedStudents(assignedStudents ,students);
    	model.addAttribute("students", students);
    	model.addAttribute("traineeshipΙd", traineeshipId);
	}
	
	@Transactional
	public void assignProfessor(int traineeshipId, Model model) {
    	Traineeship traineeship = TraineeshipRepo.findById(traineeshipId);
    	List<Professor> professors = ProfessorRepo.findAll();
    	model.addAttribute("professors", professors);
    	model.addAttribute("traineeship", traineeship);
	}
	
	@Transactional
	public void assignProfessor(int traineeshipId, int professorId) {
    	Traineeship traineeship = TraineeshipRepo.findById(traineeshipId);
    	Professor professor = ProfessorRepo.findById(professorId); 	
    	traineeship.setProfessor(professor);
		
	}
	
	
    public List<Traineeship> noAssignedTraineeships(List<Traineeship> assignedTraineeships, List<Traineeship> traineeships){
		List<Integer> appliedIds = assignedTraineeships.stream().map(Traineeship::getId).collect(Collectors.toList());
		List<Integer> allIds = traineeships.stream().map(Traineeship::getId).collect(Collectors.toList());
		allIds.removeAll(appliedIds);
		assignedTraineeships = TraineeshipRepo.findAllById(allIds);
		return assignedTraineeships;
	}
    
    public List<Student> noAssignedStudents(List<Student> assignedStudents, List<Student> students){
		List<Integer> appliedIds = assignedStudents.stream().map(Student::getId).collect(Collectors.toList());
		List<Integer> allIds = students.stream().map(Student::getId).collect(Collectors.toList());
		allIds.removeAll(appliedIds);
		students = StudentRepo.findAllById(allIds);
		return students;
	}
	
}


