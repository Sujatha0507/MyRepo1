package in.sujatha;

public class Car {
	private IEngine eng;

//	public Car() {
//		System.out.println("Car::zero-param constructor");
//	}
//
//	public Car(IEngine eng) {
//		System.out.println("Car::param constructor");
//		this.eng = eng;
//	}
	
	public void setEng(IEngine eng) {
		System.out.println("setEng() called");
		this.eng = eng;
	}

	public void drive() {
		int start = eng.start();
		if (start >= 1) {
			System.out.println("Journey started...");
		} else {
			System.out.println("Engine trouble...");
		}
	}
}
