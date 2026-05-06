package myy803.springboot.sb_tutorial_7_signup_signin.dao;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Company;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Traineeship;

public interface TraineeshipRepo extends JpaRepository<Traineeship , Integer>{
	List<Traineeship> findAll();
	void deleteById(int id);
	Traineeship findById(int Id);
	List <Traineeship> findByProfessor(Professor professor);
	List<Traineeship> findByAvailableTrue();
	List<Traineeship> findByAvailableFalse();
	List<Traineeship> findByAvailableAndCompany(boolean available, Company company);
	List<Student> findStudentsById(int id);
	List<Traineeship> findByCompany(Company company);
	List<Traineeship> findByCompanyAndStudentIsNotNull(Company company);
}
