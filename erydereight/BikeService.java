package erydereight;
import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.ArrayDeque;
import java.util.Iterator;

public class BikeService {
    private String emailAddress;
    private LocalDateTime tripStartTime;
    private boolean locationValid=false;
    UserRegistration user=new UserRegistration();
    ActiveRental  activeRental;
    RentalService rentalService;
    LinkedList<ActiveRental> activeRentalsList=new LinkedList<>();
    Stack<ERyderLog> logs=new Stack<>();
    Queue<BikeRequest> bikeRequest=new ArrayDeque<>();
    
    public boolean getLocationValid(){
        return locationValid;
    }
    public void setEmailAddress(String emailAddress){
        this.emailAddress=emailAddress;
    }
    public String getEmailAddress(){
        return emailAddress;
    }
    public Queue<BikeRequest> getBikeRequest(){
        return bikeRequest;
    }
    
   
    public void addLog(String event){
        ERyderLog eryder=new ERyderLog(
            activeRental.getBikeID(),
            //logID,
            //bikeID,"Bike reserved at location: "+location
            //rentalService.getLocation(),
            event,
            LocalDateTime.now()
        );
        logs.push(eryder);

    }
    public void viewSystemLogs(){
        for(ERyderLog ery:logs){
            System.out.println(ery);
        }
    }
        
    public String validateLocation(String location){
        for(Bike bike: BikeDatabase.bikes){
            if(bike.getLocation().equals(location)&&bike.getIsAvailable()==true){
                System.out.println("A bike is available at the location you requested.");
                locationValid=true;
                return bike.getBikeID();
            }
        }
        System.out.println("Sorry, no bikes are available at the location you requested. Please try again later.");
        return null;
    }

    public void reserveBike(String bikeID){
        if(bikeID.equals("null")){
            BikeRequest bikeRequestObject=new BikeRequest(rentalService.getEmailAddress(),rentalService.getLocation(),LocalDateTime.now());
            bikeRequest.add(bikeRequestObject);
            System.out.println("Sorry, we're unable to reserve a bike at this time. Please try again later.");
        }
        else{
            for(Bike bike: BikeDatabase.bikes){
                if(bike.getBikeID().equals(bikeID)){
                    tripStartTime=LocalDateTime.now();
                    bike.setIsAvailable(false);
                    bike.setLastUsedTime(tripStartTime);
                    System.out.println("Reserving the bike with the ID:"+bikeID+". \nPlease following the on-screen instructions to locate the bike and start your pleasant journey.");
                    activeRental=new ActiveRental(bikeID,getEmailAddress(),tripStartTime);
                    activeRentalsList.add(activeRental);
                    break;
                }
            }
        }
    }

    public void releaseBike(String bikeID){
        for(Bike bike:BikeDatabase.bikes){
            if(bike.getBikeID().equals(bikeID)) {
                bike.setIsAvailable(true);
                bike.setLastUsedTime(LocalDateTime.now());
                break;
            }
        }
    }
    public void removeTrip(String bikeID){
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
                if(!bikeRequest.isEmpty()){
                    bikeRequest.poll();
                    
                }
                break;
            }
            
        }
        
    }
}

