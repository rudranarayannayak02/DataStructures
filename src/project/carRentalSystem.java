package project;

public class carRentalSystem {
   
}

class Car{
	private String carId;
	private String Brand;
	private String Model;
	private double BasePricePerDay;
	private boolean isAvailable;
	
	Car(String carId,String Brand,String Model,double BasePricePerDay ){
		this.carId=carId;
		this.Brand=Brand;
		this.Model=Model;
		this.BasePricePerDay=BasePricePerDay;
		this.isAvailable=true;
	}
	public String getcarId() {
		return carId;
	}
	
	public String getModel() {
		return Model;
	}
	
	public String getBrand() {
		return Brand;
	}
	public double calculatePrice(int rentalDays) {
		return BasePricePerDay*rentalDays;
	}
	
	public boolean isAvailable() {
		return isAvailable;
	}
	public void rent() {
		isAvailable=false;
	}
	public void returnCar() {
		isAvailable=true;
	}
}

class Customer{
	private String customerId;
	private String Name;
	Customer (String coustomerId,String Name){
		this.customerId=customerId;
		this.Name=Name;
	}
	public String getcoustomerId() {
		return customerId;
	}
	public String Name() {
		return Name;
	}
}

class Rental {
	private Car car;
	private Customer customer;
	private int days;
	
	Rental (Car car,Customer customer,int days){
		this.car=car;
		this.customer=customer;
		this.days=days;
	}
	public Car getCar() {
		return car;
	}
	public Customer getCustomer() {
		return customer;
	}
	public int getDays() {
		return days;
	}
}
