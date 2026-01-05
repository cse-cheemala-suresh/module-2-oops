class Employee{
	int id;
	String name;
	String mailId;
	long contactNumber;
	static String city;
	static String state;
	static String country;
	public static void entry(){
		System.out.println("Employee can enter into the campus");
	}
	public static void login(){
		System.out.println("Employee can login into the Office");
	}
	public static void shortBreak(){
		System.out.println("Employee went for tea");
	}
	public static void meeting(){
		System.out.println("Employee is in a Meeting");
	}
	public static void longBreak(){
		System.out.println("Employee went for Lunch");
	}
	public static void logout(){
		System.out.println("Employee can logout from the Office");
	}
	public static void exit(){
		System.out.println("Employee can exit from the Campus");
	}
}