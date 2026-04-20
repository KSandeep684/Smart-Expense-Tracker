import java.util.*;
public  abstract class Ride {
	 private int rideId;
	 private double distance;
	private double baseFare;
	
	Ride(int rideId, double distance, double baseFare){
		this.rideId=rideId;
		this.distance=distance;
		this.baseFare=baseFare;
	}
	public int getrideId() {
		return rideId;
	}
	public void setrideId(int rideId) {
		rideId=rideId;
	}
	public double getdistance() {
		return distance;
	}
	public void setdistance(double distance) {
		if(distance>0) {
			this.distance=distance;
		}else {
			this.distance=1;
		}
	}
	public double getbaseFare() {
		return baseFare;
	}
	public void setbaseFare(double baseFare) {
		if(baseFare>0) {
			this.baseFare=baseFare;
		}else {
			this.baseFare=0;
		}
	}
	abstract double caluclateFare();
	public  void displayRideDetails() {
		System.out.println("Ride Id: "+rideId + "Fare : "+caluclateFare());
	}

}
