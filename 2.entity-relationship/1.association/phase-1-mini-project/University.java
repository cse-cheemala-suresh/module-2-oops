public class University{
	private int id;
	private String name;
	private String mailId;
	private long contactNumber;
	private College college;
	public University(){

	}
	public University(int id, String name, String mailId, long contactNumber, College college){
		this.id = id;
		this.name = name;
		this.mailId = mailId;
		this.contactNumber = contactNumber;
		this.college = college;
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
	public College getCollege(){
		return college;
	}
	public void setCollege(College college){
		this.college = college;
	}
	public void displayUniversityDetails(){
		System.out.println("University Details");
		System.out.println("---------------------");
		System.out.println("University ID : "+getId());
		System.out.println("University Name : "+getName());
		System.out.println("University Mail Id : "+getMailId());
		System.out.println("University Contact Number : "+getContactNumber());
		System.out.println();
	}
	// public void createCollege(College college){
	// 	if(this.college == null && college != null){
	// 		this.setCollege(college);
	// 		System.out.println("College Created");
	// 	}else{
	// 		System.out.println("College Not Created");
	// 	}
	// 	System.out.println();
	// }
	public void readCollege(){
		if(this.getCollege() != null){
			this.getCollege().displayCollegeDetails();
			System.out.println("College details Displayed");
		}else{
			System.out.println("College details not displayed");
		}
		System.out.println();
	}
	public void updateCollege(int id, String name, String mailId, long contactNumber){
		if(id > 0 && name != null && mailId != null && contactNumber != 0){
			if(this.getCollege().getId() == id){
				this.getCollege().setName(name);
				this.getCollege().setMailId(mailId);
				this.getCollege().setContactNumber(contactNumber);
				System.out.println("College details Updated");
			}else{
				System.out.println("College details not updated");
			}
		}else{
			System.out.println("Invalid Data");
		}
		System.out.println();
	}
	public void deleteCollege(int id){
		if(id > 0){
			if(this.getCollege().getId() == id){
				this.setCollege(null);
				System.out.println("College Deleted");
			}else{
				System.out.println("College not deleted");
			}
		}else{
			System.out.println("Invalid Data");
		}
		System.out.println();
	}
}
