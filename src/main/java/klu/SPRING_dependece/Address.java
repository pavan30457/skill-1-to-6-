package klu.SPRING_dependece;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class Address {
	
 String Street,City; 
 
 public Address() {
		
	}

 public String getStreet() {
	return Street;
 }

 public void setStreet(String street) {
	Street = street;
 }

 public Address(String street, String city) {
	super();
	Street = street;
	City = city;
}

 public String getCity() {
	return City;
 }

 public void setCity(String city) {
	City = city;
 }

 @Override
 public String toString() {
	return "Address [Street=" + Street + ", City=" + City + "]";
 }
 
 
 
}
