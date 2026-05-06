package myy803.springboot.sb_tutorial_7_signup_signin.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;


@Entity
@Table(name = "traineeship")
public class Traineeship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @ManyToOne
    @JoinColumn(name = "professor_id")
    private Professor professor;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
    
    @ManyToMany(mappedBy = "appliedTraineeships")
    private List<Student> students;
    
    @Column(name = "company_name")
    private String companyName;
    
    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;
    
    @Column(name = "available")
    private boolean available;
    
    @Column(name = "description")
    private String description;
    
    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;
    
    @Column(name = "skills")
    private String skills;
    
    @Column(name = "interests")
    private String interests;
    
    @Column(name = "logbook")
    private String logbook;
    
    @Column(name = "company_evalutation")
    private int companyEvalutation;
    
    @Column(name = "professor_evalutation")
    private int professorEvalutation;
    
    
    @ManyToMany(mappedBy = "appliedTraineeships")
    private List<Student> applicants = new ArrayList<>();
    
    // Constructors
    public Traineeship() {}

    public Traineeship(Professor professor, Student student, Company company) {
        this.professor = professor;
        this.student = student;
        this.company = company;
    }

    //Getters
    public int getId() {
        return id;
    }

    public String getSkills() {
        return skills;
    }
    
    public String getInterests() {
        return interests;
    }
    
    public Professor getProfessor() {
        return professor;
    }

    public Student getStudent() {
        return student;
    }
    
    public boolean getAvailable() {
        return available;
    }

    public Company getCompany() {
        return company;
    }
    
    public String getDescription() {
        return description;
    }

    public String getCompanyName() {
        return companyName;
    }
    
    public int getProfessorEvalutation() {
    	return professorEvalutation;
    }
    
    public int getCompanyEvalutation() {
    	return companyEvalutation;
    }
    
    public String getLogbook() {
    	return logbook;
    }
    
    public void setCompanyEvalutation(int companyEvalutation) {
    	this.companyEvalutation = companyEvalutation;
    }
    
    public void setProfessorEvalutation(int professorEvalutation) {
    	this.professorEvalutation = professorEvalutation;
    }
    
    public void setLogbook(String logbook) {
    	this.logbook = logbook;
    }
    
    public LocalDate getStartDate() {
        return startDate;
    }
    
    public LocalDate getEndDate() {
        return endDate;
    }
    

    
    
    //
    //Setters
    //

    
    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    public void setDescription(String description) {
       this.description = description;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    
    public void setEndDate(LocalDate endDate) {
    	this.endDate = endDate;
    }
    
    public void setInterest(String interests) {
        this.interests = interests;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

}
