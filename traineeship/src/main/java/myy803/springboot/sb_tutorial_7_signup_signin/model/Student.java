package myy803.springboot.sb_tutorial_7_signup_signin.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @OneToOne
    @JoinColumn(name = "assigned_traineeship")
    private Traineeship assignedTraineeship;
    
    @ManyToMany
    @JoinTable(
        name = "student_traineeship_applications",  
        joinColumns = @JoinColumn(name = "student_id"),  
        inverseJoinColumns = @JoinColumn(name = "traineeship_id"))
    private List<Traineeship> appliedTraineeships = new ArrayList<>();

    
    @Column(name = "full_name")
    private String fullName;

    @Column(name = "university_id")
    private String universityId;

    @Column(name = "interests")
    private String interests; // Comma-separated values

    @Column(name = "skills")
    private String skills; // Comma-separated values

    @Column(name = "preferred_location")
    private String preferredLocation;
    
    @Column(name = "applied")
    private boolean applied;
    
    @Column(name = "assigned")
    private boolean assigned;
    

    
    public Student() {
        super();
    }

    public Student(String fullName, String universityId, String interests, String skills, String preferredLocation) {
        super();
        this.fullName = fullName;
        this.universityId = universityId;
        this.interests = interests;
        this.skills = skills;
        this.preferredLocation = preferredLocation;
    }

    public void setUser(User user) {
        this.user = user;
    }
    
    public void setAppliedTraineeships(List<Traineeship> appliedTraineeships) {
    	this.appliedTraineeships = appliedTraineeships;
    }
    
    public List<Traineeship> getAppliedTraineeships() {
    	return appliedTraineeships;
    }
    
	public void setId(Integer id) {
        this.id = id;
    }
	
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setApplied(boolean applied) {
        this.applied = applied;
    }
    
    public void setAssigned(boolean assigned) {
        this.assigned = assigned;
    }
	
    public boolean getApplied() {
        return applied;
    }
    
    public boolean getAssigned() {
        return assigned;
    }
    
    public Traineeship getAssignedTraineeship() {
        return assignedTraineeship;
    }
	
    public String getFullName() {
        return fullName;
    }
    
	public User getUser(){
        return user;
    }
    
    public int getId() {
        return id;
    }
    
    public String getUniversityId() {
        return universityId;
    }

    public void setUniversityId(String universityId) {
        this.universityId = universityId;
    }

    public String getInterests() {
        return interests;
    }

    public void setInterests(String interests) {
        this.interests = interests;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getPreferredLocation() {
        return preferredLocation;
    }

    public void setPreferredLocation(String preferredLocation) {
        this.preferredLocation = preferredLocation;
    }
    
    public void setAssignedTraineeship(Traineeship assignedTraineeship) {
        this.assignedTraineeship = assignedTraineeship;
    }
    
    public void applyToTraineeship(Traineeship traineeship) {
        appliedTraineeships.add(traineeship);
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", fullName=" + fullName + ", universityId=" + universityId +
                ", interests=" + interests + ", skills=" + skills + ", preferredLocation=" + preferredLocation + "]";
    }
}