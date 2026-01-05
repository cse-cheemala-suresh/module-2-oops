class JavaApplication{
	public static void execution(){
		Student student = new Student(1, "Raj", "raj@gmail.com", 9876543210l);
		student.displayStudentDetails();

		Project project = new Project(1, "E-Commerce", "Java Based Web Application");
		project.displayProjectDetails();

		student.createProject(project);

		student.readProject();

		student.updateProject(1, "lot", "JS Based Web Application");

		student.readProject();

		student.deleteProject(1);

		student.readProject();
	}
}