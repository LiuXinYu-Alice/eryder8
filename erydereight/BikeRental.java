package erydereight;
/*import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;
public class BikeRental {
    private boolean isRegisteredUser;
    private String emailAddress;
    private String  location;
    private LocalDateTime tripStartTime;
    private String  bikeID;
    private boolean locationValid;

    UserRegistration user=new UserRegistration();

    ActiveRental  activeRental;

    LinkedList<ActiveRental> activeRentalsList=new LinkedList<>();

    public void simulateApplicationInput(){
        System.out.println("This is the simulation of the e-bike rental process.");
        Scanner sc= new Scanner(System.in);
        System.out.println("isRegisteredUser:");
        isRegisteredUser=sc.nextBoolean();
        sc.nextLine();

        System.out.println("emailAddress:");
        emailAddress=sc.nextLine();

        System.out.println("location:");
        location=sc.nextLine();

        System.out.println("\nSimulating the analysis of the rental request.");

        bikeID=analyseRequest(isRegisteredUser,emailAddress,location);

        if(locationValid!=true){
            sc.close();
            return ;
        }
        System.out.println("\nSimulating e-bike reservation…");

        reserveBike(bikeID);
        System.out.println("\nDisplaying the active rentals…");

        viewActiveRentals();
        System.out.println("Simulating the end of the trip…");

        removeTrip(bikeID);
        System.out.println("\nDisplaying the active rentals after trip end…");

        viewActiveRentals();

        sc.close();
    }

    private String analyseRequest(boolean isRegisteredUser,String emailAddress,String location){
        if (isRegisteredUser) {
            System.out.println("Welcome back, "+emailAddress+"!");
        }
        else{
            System.out.println("You’re not our registered user. Please consider registering.");
            user.registration();
        }
        bikeID=validateLocation(location);
        return bikeID;
    }

    private String validateLocation(String location){
        for(Bike bike: BikeDatabase.bikes){
            if(bike.getLocation().equals(location)&&bike.getIsAvailable()==true){
                System.out.println("A bike is available at the location you requested.");
                locationValid=true;
                return bike.getBikeID();
            }
        }
        System.out.println("Sorry, no bikes are available at the location you requested. Please try again later.");
        return "null";
    }

    private void reserveBike(String bikeID){
        if(bikeID.equals("null")){
            System.out.println("Sorry, we're unable to reserve a bike at this time. Please try again later.");
        }
        else{
            for(Bike bike: BikeDatabase.bikes){
                if(bike.getBikeID().equals(bikeID)){
                    tripStartTime=LocalDateTime.now();
                    bike.setIsAvailable(false);
                    bike.setLastUsedTime(tripStartTime);
                    System.out.println("Reserving the bike with the ID:"+bikeID+". \nPlease following the on-screen instructions to locate the bike and start your pleasant journey.");
                    activeRental=new ActiveRental(bikeID,emailAddress,tripStartTime);
                    activeRentalsList.add(activeRental);
                    break;
                }
            }
        }
    }
    
    private void viewActiveRentals(){
        if (activeRentalsList.isEmpty()) {
            System.out.println("No active rentals at the moment.");
        }
        else{
            System.out.println("Active Rentals:");
            for(ActiveRental list: activeRentalsList){
                System.out.println(list);
            }
        }
    }

    private void removeTrip(String bikeID){
        Iterator<ActiveRental> iter=activeRentalsList.iterator();
        while(iter.hasNext()){
            ActiveRental active=iter.next();
            if(active.getBikeID().equals(bikeID)){
                iter.remove();
                break;
            }
        }
        for(Bike bike:BikeDatabase.bikes){
            if(bike.getBikeID().equals(bikeID)) {
                bike.setIsAvailable(true);
                bike.setLastUsedTime(LocalDateTime.now());
                break;
            }
        }
    }
}*/

