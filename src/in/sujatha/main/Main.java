package in.sujatha.main;

import java.lang.reflect.Field;

import in.sujatha.Car;
import in.sujatha.DieselEngine;

public class Main {
	public static void main(String[] args) throws Exception {
//		Car car = new Car(new PetrolEngine()); // constructor injection
		
		
//		Car car=new Car();
//		car.setEng(new DieselEngine()); // setter injection
//		car.drive();
		
		
		
		//field injection
		
		Class<?> forName = Class.forName("in.sujatha.Car");
		Object newInstance = forName.newInstance();
		Car carObj = (Car)newInstance;
		Field declaredField = forName.getDeclaredField("eng");
		declaredField.setAccessible(true);
		declaredField.set(carObj, new DieselEngine());
		carObj.drive();
	}
	
}
