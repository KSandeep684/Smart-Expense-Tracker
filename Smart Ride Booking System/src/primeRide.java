
public class primeRide extends Ride {

	primeRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
		
	}
	public double caluclateFare() {
		return getbaseFare() + (getdistance() *10) +50;
	}
	

}
