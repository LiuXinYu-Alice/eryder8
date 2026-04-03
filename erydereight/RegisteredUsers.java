package erydereight;

public class RegisteredUsers {
    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private long cardNumber;
    private String cardProvider;
    private String cardExpiryDate;
    private int cvv;
    private String userType;
    private String[] lastThreeTrips;

    public void setFullName(String fullName){
        this.fullName=fullName;
    }
    
    public String getFullName(){
        return fullName;
    }
    public void setEmailAddress(String emailAddress){
        this.emailAddress=emailAddress;
    }
    
    public String getEmailAddress(){
        return emailAddress;
    }
    public void setDateOfBirth(String dateOfBirth){
        this.dateOfBirth=dateOfBirth;
    }
    
    public String getDateOfBirth(){
        return dateOfBirth;
    }
    public void setCardNumber(Long cardNumber){
        this.cardNumber=cardNumber;
    }
    
    public Long getCardNumber(){
        return cardNumber;
    }
    public void setCardProvider(String cardProvider){
        this.cardProvider=cardProvider;
    }
    
    public String getCardProvider(){
        return cardProvider;
    }
    public void setCardExpiryDate(String cardExpiryDate){
        this.cardExpiryDate=cardExpiryDate;
    }
    
    public String getCardExpiryDate(){
        return cardExpiryDate;
    }
    public void setCvv(int cvv){
        this.cvv=cvv;
    }
    
    public int getCvv(){
        return cvv;
    }
    public void setUserType(String userType){
        this.userType=userType;
    }
    
    public String getUserType(){
        return userType;
    }
    public void setLastThreeTrips(String[] lastThreeTrips){
        this.lastThreeTrips=lastThreeTrips;
    }
    
    public String[] getLastThreeTrips(){
        return lastThreeTrips;
    }
    public RegisteredUsers(String fullName,String emailAddress,String dateOfBirth,long cardNumber,String cardExpiryDate,String cardProvider,int cvv,String userType,String[] lastThreeTrips){
        this.fullName=fullName;
        this.emailAddress=emailAddress;
        this.dateOfBirth=dateOfBirth;
        this.cardNumber=cardNumber;
        this.cardExpiryDate=cardExpiryDate;
        this.cardProvider=cardProvider;
        this.cvv=cvv;
        this.userType=userType;
        this.lastThreeTrips=lastThreeTrips;
    }
    public RegisteredUsers(){
    }

    @Override
    public String toString(){
        return "User Type: "+userType+ 
                "\nFull Name: "+fullName + 
                "\nEmail Address: "+emailAddress+ 
                "\nDate of Birth: "+dateOfBirth + 
                "\nCard Number: "+cardNumber + 
                "\nCard Provider: "+cardProvider + 
                "\nCard Expiry Date: "+cardExpiryDate;
    }
}
