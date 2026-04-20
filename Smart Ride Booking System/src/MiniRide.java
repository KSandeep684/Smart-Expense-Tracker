
public class MiniRide extends Ride {
	public MiniRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
	}
	public double caluclateFare() {
		return getbaseFare() + (getdistance()*10);
	}

}
