package myy803.springboot.sb_tutorial_7_signup_signin.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;


public interface StudentRepo  extends JpaRepository<Student, Integer>{
	Student findByUser(User user);
	List<Student> findByAppliedTrue();
	Student findById(int id);
	List<Student> findByAssignedTrue();
	
	@Query("SELECT s FROM Student s JOIN s.appliedTraineeships t WHERE t.id = :traineeshipId")
	List<Student> findApplicantsByTraineeshipId(@Param("traineeshipId") int traineeshipId);
}
