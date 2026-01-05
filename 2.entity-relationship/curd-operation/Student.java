public class Student{
	private int id;
	private String name;
	private String mailId;
	private long contactNumber;
	private Project project;
	public Student(){

	}
	public Student(int id, String name, String mailId, long contactNumber){
		this.id = id;
		this.name = name;
		this.mailId = mailId;
		this.contactNumber = contactNumber;
	}
	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id = id;
	}
	public String getName(){
		return name;
	}
	public void setName(String name){
		this.name = name;
	}
	public String getMailId(){
		return mailId;
	}
	public void setMailId(String mailId){
		this.mailId = mailId;
	}
	public long getContactNumber(){
		return contactNumber;
	}
	public void setContactNumber(long contactNumber){
		this.contactNumber = contactNumber;
	}
	public Project getProject(){
		return project;
	}
	public void setProject(Project project){
		this.project = project;
	}
	public void displayStudentDetails(){
		System.out.println("Student Details");
		System.out.println("_______________");
		System.out.println("Student ID : "+getId());
		System.out.println("Student Name : "+getName());
		System.out.println("Student mailId : "+getMailId());
		System.out.println("Student Contact Number : "+getContactNumber());
		System.out.println();
	}
	public void createProject(Project project){
		if(this.getProject() == null && project != null){
			this.setProject(project);//this.project = project; and this refers to current object(here curret object is student)
			System.out.println("Project Created");
		}else{
			System.out.println("Project Not Created");
		}
		System.out.println();
	}
	public void readProject(){
		if(this.getProject() != null){
			this.getProject().displayProjectDetails();
			System.out.println("Project Displayed");
		}else{
			System.out.println("Project Details Not Displayed");
		}
		System.out.println();
	}
	public void updateProject(int id, String name, String descreption){
		if(id > 0 && name != null && descreption != null){
			if(this.getProject().getId() == id){
				this.getProject().setName(name);
				this.getProject().setDescription(descreption);
				System.out.println("Project Updated");
			}else{
				System.out.println("Project Not Updated");
			}
		}else{
			System.out.println("Invalid Data");
		}
		System.out.println();
	}
	public void deleteProject(int id){
		if(id > 0){
			if(this.getProject().getId() == id){
				this.setProject(null);
				System.out.println("Deleted Project");
			}else{
				System.out.println("Project Not Deleted");
			}
		}else{
			System.out.println("Invalid Data");
		}
		System.out.println();
	}
}