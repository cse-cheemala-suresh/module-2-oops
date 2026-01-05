public class Engine{
	private double cc;
	private int hp;
	private int cylinderCount;
	public Engine(double cc, int hp, int cylinderCount){
		this.cc = cc;
		this.hp = hp;
		this.cylinderCount = cylinderCount;
	}
	public double getCc(){
		return cc;
	}
	public int getHp(){
		return hp;
	}
	public int getCylinderCount(){
		return cylinderCount;
	}
	public void displayEngineDetails(){
		System.out.println("Engine Details");
		System.out.println("______________________");
		System.out.println("CC : "+getCc());
		System.out.println("HP : "+getHp());
		System.out.println("Cylinder Count : "+getCylinderCount());
		System.out.println();
	}
}