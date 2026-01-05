public class College{
	private int id;
	private String name;
	private String mailId;
	private long contactNumber;
	private Department department;
	public College(){

	}
	public College(int id, String name, String mailId, long contactNumber, Department department){
		this.id = id;
		this.name = name;
		this.mailId = mailId;
		this.contactNumber = contactNumber;
		this.department = department;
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
	public Department getDepartment(){
		return department;
	}
	public void setDepartment(Department department){
		this.department = department;
	}
	public void displayCollegeDetails(){
		System.out.println("College Details");
		System.out.println("---------------------");
		System.out.println("College ID : "+getId());
		System.out.println("College Name : "+getName());
		System.out.println("College Mail Id : "+getMailId());
		System.out.println("College Contact Number : "+getContactNumber());
		System.out.println();
	}
	// public void createDepartment(Department department){
	// 	if(this.department == null && department != null){
	// 		this.setDepartment(department);
	// 		System.out.println("Department Created");
	// 	}else{
	// 		System.out.println("Department Not Created");
	// 	}
	// 	System.out.println();
	// }
	public void readDepartment(){
		if(this.getDepartment() != null){
			this.getDepartment().displayDepartmentDetails();
			System.out.println("Department details Displayed");
		}else{
			System.out.println("Department details not displayed");
		}
		System.out.println();
	}
	public void updateDepartment(int id, String name, String hod, String mailId, long contactNumber){
		if(id > 0 && name != null && mailId != null && contactNumber != 0){
			if(this.getDepartment().getId() == id){
				this.getDepartment().setName(name);
				this.getDepartment().setHod(hod);
				this.getDepartment().setMailId(mailId);
				this.getDepartment().setContactNumber(contactNumber);
				System.out.println("Department details Updated");
			}else{
				System.out.println("Department details not updated");
			}
		}else{
			System.out.println("Invalid Data");
		}
		System.out.println();
	}
	public void deleteDepartment(int id){
		if(id > 0){
			if(this.getDepartment().getId() == id){
				this.setDepartment(null);
				System.out.println("Department Deleted");
			}else{
				System.out.println("Department not deleted");
			}
		}else{
			System.out.println("Invalid Data");
		}
		System.out.println();
	}
}