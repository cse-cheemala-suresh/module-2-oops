import java.util.*;
class JavaApplication{
	public static Employee employee;
	public static void execution(){
		Scanner scanner = new Scanner(System.in);
		boolean option = true;

		do{
			System.out.println("Choose Option");
			System.out.println("1.Create Employee");
			System.out.println("2.Read Employee");
			System.out.println("3.Update Employee");
			System.out.println("4.Delete Employee");
			System.out.println("5.Exit");

			System.out.println("Enter your Choice");
			int choice = scanner.nextInt();

			if(choice == 5){
				option = false;
			}

			switch(choice){
				case 1: {
					System.out.println("Enter employee Id : ");
					int id = scanner.nextInt();
					System.out.println("Enter Employee Name : ");
					String name = scanner.next();
					System.out.println("Enter Employee Age : ");
					int age = scanner.nextInt();
					System.out.println("Enter Employee MailId : ");
					String mailId = scanner.next();
					employee = new Employee(id, name, age, mailId);
					break;
				}
				case 2: {
					System.out.print("Employee Id : ");
					System.out.println(employee.getId());
					System.out.print("Employee Name : ");
					System.out.print(employee.getName());
					System.out.print("Employee age : ");
					System.out.println(employee.getAge());
					System.out.print("Employee MailId : ");
					System.out.println(employee.getMailId());
					break;
				}
				case 3: {
					System.out.println("Enter employee Id : ");
					int id = scanner.nextInt();
					employee.setId(id);
					System.out.println("Enter Employee Name : ");
					String name = scanner.next();
					employee.setName(name);
					System.out.println("Enter Employee Age : ");
					int age = scanner.nextInt();
					employee.setAge(age);
					System.out.println("Enter Employee MailId : ");
					String mailId = scanner.next();
					employee.setMailId(mailId);
					break;
				}
				case 4: {
					employee = null;
					break;
				}
				case 5: {
					System.out.println("Thank You! Visit Again!");
					break;
				}
				default :{
					System.out.println("Invalid!");
				}
			}
		}while(option);

		Student student = new Student();

		//indirect read operation -- safe
		System.out.println(student.getId());
		System.out.println(student.getName());

		//indirect write operation -- safe
		student.setId(1);
		student.setName("Raja");

		//indirect read operation -- safe
		System.out.println(student.getId());
		System.out.println(student.getName()); 

		//GmailAccount.java
		GmailAccount ga = new GmailAccount("Suresh", "Cheemala", 9876543210l, "suresh@gmail.com", "vjvbebjnvhwb");
		System.out.println(ga.getFirstName());
		System.out.println(ga.getLastName());
		System.out.println(ga.getContactNumber());
		System.out.println(ga.getMailId());
		System.out.println(ga.getPassword());
	}
}