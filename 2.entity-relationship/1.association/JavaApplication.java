class JavaApplication{
	public static void execution(){
		Engine engine = new Engine(1200, 4, 500);
		MediaPlayer mediaPlayer = new MediaPlayer("Sony", 20000, "India");
		//Dependency Injection - Constructor
		Car car = new Car("Hyundi - Creta", "Crimson", 2500000, "India", engine);
		car.displayCarDetails();
		car.getEngine().displayEngineDetails();
		//Dependency Injection - Setter Method
		car.setMediaPlayer(mediaPlayer);
		car.getMediaPlayer().displayMediaPlayerDetails();
 
	}
}