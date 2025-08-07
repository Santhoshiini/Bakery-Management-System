package BAKERY;

public class Bakary {
	String ownerName;
	String bakeryName;
	String famousSweet;
	String famousSavory;
	int noOfservents;
	
	Bakary(String ownerName,String bakeryName,String famousSweet,String famousSavory,int noOfservents){
		this.ownerName=ownerName;
		this.bakeryName=bakeryName;
		this.famousSweet=famousSweet;
		this.famousSavory=famousSavory;
		this.noOfservents=noOfservents;
	}
	
	public String toString() {
	    return String.format("%-10s %-10s %-10s %-10s %-5d",
	                         ownerName, bakeryName, famousSweet, famousSavory, noOfservents);
	}


	
	
}
