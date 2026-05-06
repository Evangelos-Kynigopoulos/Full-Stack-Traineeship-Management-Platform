package myy803.springboot.sb_tutorial_7_signup_signin.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Company;
import myy803.springboot.sb_tutorial_7_signup_signin.model.User;

public interface CompanyRepo extends JpaRepository<Company, Integer>{

	Company findByUser(User user);
}
