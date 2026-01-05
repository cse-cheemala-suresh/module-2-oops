public class Department{
	private int id;
	private String name;
	private String hod;
	private String mailId;
	private long contactNumber;
	private Student student;
	public Department(){

	}
	public Department(int id, String name, String hod, String mailId, long contactNumber){
		this.id = id;
		this.name = name;
		this.hod = hod;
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
	public String getHod(){
		return hod;
	}
	public void setHod(String hod){
		this.hod = hod;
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
	public Student getStudent(){
		return student;
	}
	public void setStudent(Student student){
		this.student = student;
	}
	public void displayDepartmentDetails(){
		System.out.println("Department Details");
		System.out.println("-------------------------");
		System.out.println("Department ID : "+getId());
		System.out.println("Department Name : "+getName());
		System.out.println("HOD of the Department : "+getHod());
		System.out.println("Mail ID of the Department : "+getMailId());
		System.out.println("Department Contact Number : "+getContactNumber());
		System.out.println();
	}
	public void createStudent(Student student){
		if(this.student == null && student != null){
			this.setStudent(student);
			System.out.println("Student Created");
		}else{
			System.out.println("Student not Created");
		}
		System.out.println();
	}
	public void readStudent(){
		if(this.getStudent() != null){
			this.getStudent().displayStudentDetails();
			System.out.println("Student Details Displayed");
		}else{
			System.out.println("Student Details not Displayed");
		}
		System.out.println();
	}
	public void updateStudent(int id, String name, String mailId, long contactNumber){
		if(id > 0 && name != null && mailId != null && contactNumber != 0){
			if(this.getStudent().getId() == id){
				this.getStudent().setName(name);
				this.getStudent().setMailId(mailId);
				this.getStudent().setContactNumber(contactNumber);
				System.out.println("Student details updated");
			}else{
				System.out.println("Student details not updated");
			}
		}else{
			System.out.println("Invalid Data!");
		}
		System.out.println();
	}
	public void deleteStudent(int id){
		if(id > 0){
			if(this.getStudent().getId() == id){
				this.setStudent(null);
				System.out.println("Student deleted");
			}else{
				System.out.println("Student not deleted");
			}
		}else{
			System.out.println("Invalid Input!");
		}
		System.out.println();
	}
}
