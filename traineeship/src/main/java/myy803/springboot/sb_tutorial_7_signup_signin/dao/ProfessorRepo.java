package myy803.springboot.sb_tutorial_7_signup_signin.dao;
import org.springframework.data.jpa.repository.JpaRepository;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;

public interface ProfessorRepo extends JpaRepository<Professor, Integer>{
	Professor findByUser(User user);
	Professor findById(int id);

}


