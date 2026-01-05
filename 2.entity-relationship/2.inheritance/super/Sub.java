class Sub extends Super{
	public String nsv = "Sub";
	public void nsm(){
		System.out.println("nsm() of Sub Class");
	}

	public void displaySubClassInfo(){
		System.out.println("Sub Class Info");
		System.out.println(this.nsv);
		this.nsm();
		System.out.println();
	}
	public void displaySuperClassInfo(){
		System.out.println("Super Class Info");
		System.out.println(super.nsv);
		super.nsm();
		System.out.println();
	}
}