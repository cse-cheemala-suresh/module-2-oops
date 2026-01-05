public class Car{
	private String brand;
	private String color;
	private double price;
	private String make;
	private Engine engine;
	public Car(String brand, String color, double price, String make, Engine engine){
		this.brand = brand;
		this.color = color;
		this.price = price;
		this.make = make;
		this.engine = engine;
	}
	private MediaPlayer mediaPlayer;
	public String getBrand(){ //Cant change the brand name so only read and same for make.
		return brand;
	}
	public String getColor(){
		return color;
	}
	public void setColor(String color){
		this.color = color;
	}
	public double getPrice(){
		return price;
	}
	public void setPrice(double price){
		this.price = price;
	}
	public String getMake(){
		return make;
	}//Read Only
	public Engine getEngine(){
		return engine;
	}
	public MediaPlayer getMediaPlayer(){
		return mediaPlayer;
	}
	public void setMediaPlayer(MediaPlayer mediaPlayer){
		this.mediaPlayer =mediaPlayer;
	}
	public void displayCarDetails(){
		System.out.println("Car Details");
		System.out.println("_______________");
		System.out.println("Brand : "+getBrand());
		System.out.println("Color : "+getColor());
		System.out.println("Price : "+getPrice());
		System.out.println("Make : "+getMake());
		System.out.println();
	}
}