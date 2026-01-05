public class Employee{
	private int id;
	private String name;
	private int age;
	private String mailId;

	public Employee(int id, String name, int age, String mailId){
		this.id = id;
		this.name = name;
		this.age = age;
		this.mailId = mailId;
	}

	public void setId(int id){
		this.id = id;
	}

	public void setName(String name){
		this.name = name;
	}

	public void setAge(int age){
		this.age = age;
	}
	public void setMailId(String mailId){
		this.mailId = mailId;
	}

	public int getId(){
		return id;
	}

	public String getName(){
		return name;
	}

	public int getAge(){
		return age;
	}

	public String getMailId(){
		return mailId;
	}
}