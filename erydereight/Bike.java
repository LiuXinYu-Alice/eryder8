package erydereight;

import java.time.LocalDateTime;

public class Bike {
    private String bikeID;
    private boolean isAvailable;
    private int  batteryLevel;
    private LocalDateTime  lastUsedTime;
    private String location;

    public Bike(){

    }
    public Bike(String bikeID,boolean isAvailable,int  batteryLevel,LocalDateTime  lastUsedTime,String location){
        this.bikeID=bikeID;
        this.isAvailable=isAvailable;
        this.batteryLevel=batteryLevel;
        this.lastUsedTime=lastUsedTime;
        this.location=location;
    }

    public void setBikeID(String bikeID){
        this.bikeID=bikeID;
    }
    public String getBikeID(){
        return bikeID;
    }

    public void setIsAvailable(boolean isAvailable){
        this.isAvailable=isAvailable;
    }
    public boolean getIsAvailable(){
        return isAvailable;
    }

    public void setBatteryLevel(int  batteryLevel){
        this.batteryLevel=batteryLevel;
    }
    public int getBatteryLevel(){
        return batteryLevel;
    }

    public void setLastUsedTime(LocalDateTime  lastUsedTime){
        this.lastUsedTime=lastUsedTime;
    }
    public LocalDateTime  getLastUsedTime(){
        return lastUsedTime;
    }

    public void setLocation(String location){
        this.location=location;
    }
    public String getLocation(){
        return location;
    }
   
    @Override
    public String toString(){
        return "bikeID:" + bikeID+"\n"+
                "isAvailable:" + isAvailable+"\n"+
                "batteryLevel:" + batteryLevel+"\n"+
                "lastUsedTime:" + lastUsedTime+"\n"+
                "location:"+location+"\n";
    }
}

