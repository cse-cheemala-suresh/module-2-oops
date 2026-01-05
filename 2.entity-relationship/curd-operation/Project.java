public class Project{
	private int id;
	private String name;
	private String descreption;
	public Project(){

	}
	public Project(int id, String name, String descreption){
		this.id = id;
		this.name = name;
		this.descreption = descreption;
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
	public String getDescription(){
		return descreption;
	}
	public void setDescription(String descreption){
		this.descreption = descreption;
	}

	public void displayProjectDetails(){
		System.out.println("Project Details");
		System.out.println("__________________");
		System.out.println("Project Id : "+getId());
		System.out.println("Project Name : "+getName());
		System.out.println("Project Descreption : "+getDescription());
		System.out.println();
	}
}