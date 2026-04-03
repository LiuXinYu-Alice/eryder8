package erydereight;

//import java.util.Iterator;

import java.util.Scanner;

public class RentalService {
    Scanner sc=new Scanner(System.in);
    private boolean isRegisteredUser;
    private String  location;
    private String  bikeID;
    UserRegistration user=new UserRegistration();
    private String emailAddress;
    ActiveRental  activeRental;
    BikeService bike=new BikeService();

    public void setLocation(String location){
        this.location=location;
    }
    public String getLocation(){
        return location;
    }
    public void setEmailAddress(String emailAddress){
        this.emailAddress=emailAddress;
    }
    public String getEmailAddress(){
        return emailAddress;
    }

    public void rentalWork(){
        System.out.println("This is the simulation of the e-bike rental process.");
        
        System.out.println("isRegisteredUser:");
        isRegisteredUser=sc.nextBoolean();
        sc.nextLine();

        System.out.println("emailAddress:");
        emailAddress=sc.nextLine();
        setEmailAddress(emailAddress);
        bike.setEmailAddress(emailAddress);

        System.out.println("location:");
        location=sc.nextLine();
        setLocation(location);

        System.out.println("\nSimulating the analysis of the rental request.");

        bikeID=analyseRequest(isRegisteredUser,emailAddress,location);

        if(bike.getLocationValid()!=true){
            sc.close();
            return ;
        }
        System.out.println("\nSimulating e-bike reservation…");

        bike.reserveBike(bikeID); 
        bike.addLog("Bike reserved at location: "+location);
        System.out.println("\nDisplaying the active rentals…");

        viewActiveRentals();
        System.out.println("Simulating the end of the trip…");

        bike.removeTrip(bikeID);
        
        //bike.releaseBike(bikeID);
        System.out.println("\nDisplaying the active rentals after trip end…");

        viewActiveRentals();

        
    }
 
    private String analyseRequest(boolean isRegisteredUser,String emailAddress,String location){
        if (isRegisteredUser) {
            System.out.println("Welcome back, "+emailAddress+"!");
        }
        else{
            System.out.println("You’re not our registered user. Please consider registering.");
            user.registration();
        }
        bikeID=bike.validateLocation(location);
        return bikeID;
    }
    
    private void viewActiveRentals(){
        if (bike.activeRentalsList.isEmpty()) {
            System.out.println("No active rentals at the moment.");
        }
        else{
            System.out.println("Active Rentals:");
            for(ActiveRental list: bike.activeRentalsList){
                System.out.println(list);
            }
        }
    }

    /*private void removeTrip(String bikeID){
        Iterator<ActiveRental> iter=bike.activeRentalsList.iterator();
        while(iter.hasNext()){
            ActiveRental active=iter.next();
            if(active.getBikeID().equals(bikeID)){
                iter.remove();
                break;
            }
        }
        
    }*/
   
}
