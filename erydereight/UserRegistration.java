package erydereight;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class UserRegistration {
    private static final double VIP_DISCOUNT_UNDER_18_BIRTHDAY=25.0;
    private static final double VIP_DISCOUNT_UNDER_18=20.0;
    private static final double VIP_BASE_FEE=100.0;

    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private long cardNumber;
    private String cardProvider;
    private String cardExpiryDate;
    private double feeToCharge;
    private int cvv;
    private String userType;
    private boolean emailValid;
    private boolean minorAndBirthday;
    private boolean minor;
    private boolean ageValid;
    private boolean cardNumberValid;
    private boolean cardStillValid;
    private boolean validCVV;

    public void registration(){
        System.out.println("Welcome to the ERyder Registration.\n" + 
                        "Here are your two options:\n" + 
                        "1. Register as a Regular User\n" + 
                        "2. Register as a VIP User\n" + 
                        "Please enter your choice (1 or 2):");
        Scanner s=new Scanner(System.in);
        int choice=s.nextInt();
        s.nextLine();
        if(choice==1){
            userType="Regular User";
        }
        else if(choice==2){
            userType="VIP User";
        }
        else{
            System.out.println("The choice is not true!");
        }

        System.out.println("Please enter your full name:");
        fullName=s.nextLine();

        System.out.println("Please enter your email address:");
        emailAddress=s.nextLine();
        emailValid=analyseEmail(emailAddress);

        System.out.println("Please enter your date of birth in the format YYYY-MM-DD:");
        dateOfBirth=s.nextLine();
        LocalDate dob=LocalDate.parse(dateOfBirth);
        ageValid=analyseAge(dob);

        System.out.println("Please enter your card number:");
        System.out.println("(only Visa, MasterCard, and American Express cards are accepted)");
        cardNumber=s.nextLong();
        s.nextLine();
        cardNumberValid=analyseCardNumber(cardNumber);

        System.out.println("Please enter your card expiry date:");
        cardExpiryDate=s.nextLine();
        cardStillValid=analyseCardExpiryDate(cardExpiryDate);

        System.out.println("Please enter the card’s CVV:");
        cvv=s.nextInt();
        s.nextLine();
        validCVV=analyseCVV(cvv);

        finalCheckpoint();
        s.close();
    }
    private boolean analyseEmail(String email){
        if((email.contains("@"))&&(email.contains("."))){
            System.out.println("Email is valid.");
        }
        else{
            System.out.println("Invalid email address. Going back to the start of the registration.");
            registration();
        }
        return true;
    }
    private boolean analyseAge(LocalDate birthday){
        LocalDate endTime=LocalDate.now();
        Period age=Period.between(birthday,endTime);
        int ageYear=age.getYears();
        if(ageYear>=18){
            System.out.println("Already an adult!");
        }
        else{
            System.out.println("No adulthood.");
        }
        boolean isBirthday=false;
        if((endTime.getDayOfMonth()==birthday.getDayOfMonth())&&(endTime.getMonthValue()==birthday.getMonthValue())){
            isBirthday=true;
        }
        if(userType.equals("VIP User")){
            if((isBirthday==true)&&(ageYear<=18)&&(ageYear>12)){
                System.out.println("Happy Birthday!");
                System.out.println("You get 25% discount on the VIP subscription fee for being born today and being under 18!");
                minorAndBirthday=true;
            }
            else if((isBirthday==false)&&(ageYear<=18)&&(ageYear>12)){
                System.out.println("You get 20% discount on the VIP subscription fee for being under 18!");
                minor=true;
            }
            else if((ageYear<=12)||(ageYear>120)){
                System.out.println("Looks like you are either too young or already dead. Sorry, you can’t be our user. Have a nice day!");
                System.exit(0);
            }
        }
        return true;
    }
    private boolean analyseCardNumber(long number){
        String cardNumStr=String.valueOf(number);
        int firstTwoDigits=0;
        int firstFourDigits=0;
        if(cardNumStr.length()>=2){
            firstTwoDigits=Integer.parseInt(cardNumStr.substring(0,2));
        }
        if(cardNumStr.length()>=4){
            firstFourDigits=Integer.parseInt(cardNumStr.substring(0,4));
        }
        if(((cardNumStr.length()==13)||(cardNumStr.length()==15))&&(cardNumStr.startsWith("4"))){
            this.cardProvider="VISA";
        }
        else if((cardNumStr.length()==16)&&(((firstTwoDigits>=51)&&(firstTwoDigits<=55))||((firstFourDigits>=2221)&&(firstFourDigits<=2720)))){
            this.cardProvider="MasterCard";
        }
        else if((cardNumStr.length()==15)&&((cardNumStr.startsWith("34"))||(cardNumStr.startsWith("37")))){
            this.cardProvider="American Express";
        }
        else{
            System.out.println("Sorry, but we accept only VISA, MasterCard, or American Express cards. Please try again with a valid card.\n" + 
                                "Going back to the start of the registration.\n");
            registration();
        }
        return true;
    }
    private boolean analyseCardExpiryDate(String expiryDate){
        int month=Integer.parseInt(expiryDate.substring(0,2));
        int year=Integer.parseInt(expiryDate.substring(3,5))+2000;
        LocalDate currentDate=LocalDate.now();
        int currentYear=currentDate.getYear();
        int currentMonth=currentDate.getMonthValue();
        if ((year>currentYear)||((year==currentYear)&&(month>=currentMonth))){
            System.out.println("Sorry, your card has expired. Please use a different card.\n" +
                                "Going back to the start fo the registration process…");
            registration();
        }
        return true;
    }
    private boolean analyseCVV(int cvv1){
        String cvvStr=String.valueOf(cvv1);
        if(((cardProvider.equals("American Express"))&&(cvvStr.length()==4))||((cardProvider.equals("VISA"))&&(cvvStr.length()==3))||((cardProvider.equals("MasterCard"))&&(cvvStr.length()==3))){
            System.out.println("Card CVV is valid.");
        }
        else{
            System.out.println("Invalid CVV for the given card.\n" + 
                                "Going back to the start of the registration process.");
            registration();
        }
        return true;
    }
    private void finalCheckpoint(){
        if(emailValid&&ageValid&&cardNumberValid&&cardStillValid&&validCVV){
            chargeFees();
        }
        else{
            System.out.println("Sorry, your registration was unsuccessful due to the following reason(s).");
            if(emailValid==false){
                System.out.println("Invalid email address");
            }
            if(ageValid==false){
                System.out.println("Invalid age");
            }
            if(cardNumberValid==false){
                System.out.println("Invalid card number");
            }
            if(cardStillValid==false){
                System.out.println("Card has expired");
            }
            if(validCVV==false){
                System.out.println("Invalid CVV");
            }
            System.out.println("Going back to the start of the registration process.");
            registration();
        }
    }
    private void chargeFees(){
        if(minorAndBirthday){
            feeToCharge=VIP_BASE_FEE*VIP_DISCOUNT_UNDER_18_BIRTHDAY*0.01;
        }
        else if (minor) {
            feeToCharge=VIP_BASE_FEE*VIP_DISCOUNT_UNDER_18*0.01;
        }
        else{
            feeToCharge=VIP_BASE_FEE;
        }
        System.out.println("Thank you for your payment. \n" + 
                        "A fee of "+feeToCharge+" has been charged to your card ending with "+String.valueOf(cardNumber).substring(String.valueOf(cardNumber).length()-4));
    }
    @Override
    public String toString(){
        String cardNumberStr=String.valueOf(cardNumber);
        String censoredPart=cardNumberStr.substring(0,cardNumberStr.length()-4).replaceAll(".","*");
        String lastFourDigits=cardNumberStr.substring(String.valueOf(cardNumber).length()-4);
        String censoredNumber=censoredPart+lastFourDigits;
        return "\nRegistration successful! Here are your details:\n" + 
                        "User Type: "+userType+ 
                        "\nFull Name: "+fullName + 
                        "\nEmail Address: "+emailAddress+ 
                        "\nDate of Birth: "+dateOfBirth + 
                        "\nCard Number: "+censoredNumber + 
                        "\nCard Provider: "+cardProvider + 
                        "\nCard Expiry Date: "+cardExpiryDate;
    }


}
