package in.sujatha.main;

import in.sujatha.Car;
import in.sujatha.PetrolEngine;

public class Main {
	public static void main(String[] args) {
		Car car=new Car(new PetrolEngine());
		car.drive();
	}
}
