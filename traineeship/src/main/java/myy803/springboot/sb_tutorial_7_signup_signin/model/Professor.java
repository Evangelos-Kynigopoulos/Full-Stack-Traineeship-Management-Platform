package myy803.springboot.sb_tutorial_7_signup_signin.model;

import jakarta.persistence.*;


@Entity
@Table(name = "professors")

public class Professor {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
	
	@Column(name = "full_name")
	private String fullName;
	
	@Column(name = "interests")
    private String interests;

	
	public Integer getId() {
		return id;
	}

	public String getFullName() {
		return fullName;
	}

	public User getUser() {
		return user;
	}
	
	public String getInterests() {
        return interests;
    }

	
	
	public void setId(Integer id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public void setUser(User user) {
    	this.user = user;
    }
	
	public void setInterests(String interests) {
        this.interests = interests;
    }
}
