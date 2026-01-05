class JavaApplication{
	public static void execution(){
		Project project = new Project(1, "Library", "Java based Web Application");
		// project.displayProjectDetails();

		Student student = new Student(1, "raj", "raj@gmail.com", 98765433210l);
		// student.displayStudentDetails();

		student.createProject(project);
		student.readProject();
		student.updateProject(1, "Chat-Application", "Created a Chat Application using Js");
		student.readProject();
		student.deleteProject(1);
		student.readProject();

		Department department = new Department(1, "CSE", "rani", "cse@gmail.com",9876543211l);
		department.displayDepartmentDetails();

		department.createStudent(student);
		department.readStudent();
		department.updateStudent(1, "ran", "ran@gmail.com", 9876543212l);
		department.readStudent();
		department.deleteStudent(1);

		College college = new College(1, "Aditya", "aditya@gmail.com", 9876543213l, department);
		college.displayCollegeDetails();

		//college.createDepartment(department);
		college.readDepartment();

		college.updateDepartment(1, "Mech", "Ravi", "mech@gmail.com",9876543214l);
		college.readDepartment();

		college.deleteDepartment(1);
		college.readDepartment();

		University university = new University(1, "LPU", "lpu@gmail.com", 9876543215l, college);
		// university.displayUniversityDetails();

		// university.createCollege(college);
		university.readCollege();

		university.updateCollege(1, "SRM", "srm@gmail.com", 9876543216l);
		university.readCollege();

		university.deleteCollege(1);
		university.readCollege();
	}
}