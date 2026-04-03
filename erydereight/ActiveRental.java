package erydereight;

import java.time.LocalDateTime;
public class ActiveRental {
    private String bikeID;
    private String userEmail;
    private LocalDateTime tripStartTime;

    public ActiveRental(){

    }
    public ActiveRental(String bikeID,String userEmail,LocalDateTime tripStartTime){
        this.bikeID=bikeID;
        this.userEmail=userEmail;
        this.tripStartTime=tripStartTime;
    }

    public void setBikeID(String bikeID){
        this.bikeID=bikeID;
    }
    public String getBikeID(){
        return bikeID;
    }

    public void setUserEmail(String userEmail){
        this.userEmail=userEmail;
    }
    public String getUserEmail(){
        return userEmail;
    }

    public void setTripStartTime(LocalDateTime tripStartTime){
        this.tripStartTime=tripStartTime;
    }
    public LocalDateTime getTripStartTime(){
        return tripStartTime;
    }

    @Override
    public String toString(){
        return "bikeID:" + bikeID+"\n"+
                "userEmail:" +userEmail+"\n"+
                "tripStartTime:"+tripStartTime+"\n";
    }
}

