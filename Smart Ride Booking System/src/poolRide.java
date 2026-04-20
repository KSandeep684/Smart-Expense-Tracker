
public class poolRide extends Ride {

	poolRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
	}
	public double caluclateFare() {
		double total=getbaseFare() + (getdistance()* 8);
		return total-(total*0.20);
	}

}
