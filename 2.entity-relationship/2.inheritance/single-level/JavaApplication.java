class JavaApplication{
	public static void execution(){
		System.out.println(Super.sv);
		Super.sm();

		Super sr = new Super();
		System.out.println(sr.nsv);

		System.out.println(Sub.sv);
		Sub.sm();

		Sub s = new Sub();
		System.out.println(s.nsv);
		s.nsm();
	}
}