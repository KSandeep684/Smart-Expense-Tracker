
public class RideService {
	public double caluclateTotalRevenue(Ride[] rides) {
		double total=0;
		for(Ride r: rides) {
			total+=r.caluclateFare();
		}
		return total;
	}
	public Ride findHighestfareRide(Ride[] rides) {
		Ride maxRide=rides[0];
		for(Ride r: rides) {
			if(r.caluclateFare()>maxRide.caluclateFare()) {
				maxRide=r;
			}
		}
		return maxRide;
	}

}
