
public class MainApp {
	public static void main(String[] args) {
		Ride[] rides=new Ride[3];
		rides[0]=new MiniRide(1,10,50);
		rides[1]=new primeRide(2,12,100);
		rides[2]=new poolRide(3,8,40);
		 for (Ride r : rides) {
	            r.displayRideDetails();
	        }

	        RideService service = new RideService();

	        
	        double totalRevenue = service.caluclateTotalRevenue(rides);
	        System.out.println("\nTotal Revenue: " + totalRevenue);

	        
	        Ride highest = service.findHighestfareRide(rides);
	        System.out.println("\nHighest Fare Ride:");
	        highest.displayRideDetails();
	}

}
