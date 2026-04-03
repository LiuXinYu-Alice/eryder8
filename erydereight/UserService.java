package erydereight;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.lang.String;

public class UserService {
    List<RegisteredUsers> registeredUsersList = new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    AdminPanel admin=new AdminPanel();
    BikeService bike=new BikeService();
    
    
   


    public void find(){
        System.out.println("1.View Queue\n"+"2.Update Queue\n"+"3.Exit");
        
        int choose2=sc.nextInt();
        sc.nextLine();
        switch (choose2) {
            case 1:
                System.out.println("veiw");
                for(BikeRequest bikeRequest:bike.bikeRequest){
                    System.out.println(bikeRequest);
                }
                break;
                
            case 2:
                System.out.println("update");
                bike.getBikeRequest().poll();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }
        
    }
    public void addNewUsers(){
        Scanner sc=new Scanner(System.in);
        System.out.println("How many user you want to add?");
        int number=sc.nextInt();
        for(int i=0;i<number;i++){
            sc.nextLine();
            System.out.println("Please enter your full name:");
            String fullName=sc.nextLine();

            System.out.println("Please enter your email address:");
            String emailAddress=sc.nextLine();

            System.out.println("Please enter your date of birth in the format YYYY-MM-DD:");
            String dateOfBirth=sc.nextLine();

            System.out.println("Please enter your card number:");
            System.out.println("(only Visa, MasterCard, and American Express cards are accepted)");
            Long cardNumber=sc.nextLong();
            sc.nextLine();

            System.out.println("Please enter your card expiry date:");
            String cardExpiryDate=sc.nextLine();

            System.out.println("Please enter the card’s CVV:");
            int cvv=sc.nextInt();
            sc.nextLine();

            System.out.println("Please enter the card provider:");
            String cardProvider=sc.nextLine();

            System.out.println("Please enter the user type:");
            String userType=sc.nextLine();

            String[] date=new String[3];
            String[] lastThreeTrips=new String[3];
            String[] source=new String[3];
            String[] destination=new String[3];
            String[] pay=new String[3];
            String[] feedback=new String[3];
            for (int loop=0;loop<=2;loop++){
                System.out.println("the date of the trip in YYYY-MM-DD format");
                date[loop]=sc.nextLine();

                System.out.println("source:");
                source[loop]=sc.nextLine();

                System.out.println("destination:");
                destination[loop]=sc.nextLine();

                System.out.println("pay:");
                pay[loop]=sc.nextLine();

                System.out.println("feedback:");
                feedback[loop]=sc.nextLine();

                StringBuilder all=new StringBuilder();
                all.append("Date: ").append(date[loop]).append(", Source: ").append(source[loop]).append(", Destination: ").append(destination[loop]).append(", Fare (€):").append(pay[loop]).append(", Feedback:").append(feedback[loop]);
                
                lastThreeTrips[loop]=all.toString();

            }
            RegisteredUsers newRegisteredUsers = new RegisteredUsers(fullName, emailAddress, dateOfBirth, cardNumber, cardExpiryDate, cardProvider, cvv, userType, lastThreeTrips);
            registeredUsersList.add(newRegisteredUsers);
        }
        sc.close();
        
    }
    public void viewRegisteredUsers(){
        if(registeredUsersList.isEmpty()){
            System.out.println("No registered users to display");
        }
        else{
            for(RegisteredUsers user:registeredUsersList){
                System.out.println(user);
            }
        }
    }
    public void removeRegisteredUsers(){
        Scanner sc=new Scanner(System.in);
        if(registeredUsersList.isEmpty()){
            System.out.println("No registered users to display");
        }
        else{
            System.out.println(" the email address of the user that must be removed");
            String emailAddress=sc.nextLine();
            Iterator<RegisteredUsers> i=registeredUsersList.iterator();
            while (i.hasNext()) {
                if(i.next().getEmailAddress().equals(emailAddress)){
                    i.remove();
                }
                else{
                    System.out.println("No user found with this email address");
                }
            }
        }
        sc.close();
    }
    public void updateRegisteredUsers(){
        
        if(registeredUsersList.isEmpty()){
            System.out.println("No registered users to remove");
        }
        else{
            System.out.println(" the email address of the user whose object must be updated:");
            Scanner sc=new Scanner(System.in);
            String emailAddress=sc.nextLine();
            RegisteredUsers newRegisteredUsers = new RegisteredUsers();
            for(RegisteredUsers user:registeredUsersList){
                if(emailAddress.equals(user.getEmailAddress())){
                    newRegisteredUsers=user;
                    break;
                }
            }
            System.out.println("Please enter your New full name:(Enter)");
            String fullName=sc.nextLine();
            if(!fullName.isEmpty()){
                newRegisteredUsers.setFullName(fullName);
            }

            System.out.println("Please enter your new email address:(Enter)");
            String emailAddress1=sc.nextLine();
            if(!emailAddress1.isEmpty()){
                newRegisteredUsers.setEmailAddress(emailAddress1);
            }

            System.out.println("Please enter your new date of birth in the format YYYY-MM-DD:(Enter)");
            String dateOfBirth=sc.nextLine();
            if(!dateOfBirth.isEmpty()){
                newRegisteredUsers.setDateOfBirth(dateOfBirth);
            }

            System.out.println("Please enter your new card number:(Enter)");
            System.out.println("(only Visa, MasterCard, and American Express cards are accepted)");
            Long cardNumber=sc.nextLong();
            sc.nextLine();
            if(cardNumber!=0L){
                newRegisteredUsers.setCardNumber(cardNumber);
            }

            System.out.println("Please enter your new card expiry date:(Enter)");
            String cardExpiryDate=sc.nextLine();
            if(!cardExpiryDate.isEmpty()){
                newRegisteredUsers.setCardExpiryDate(cardExpiryDate);
            }

            System.out.println("Please enter the new card’s CVV:(Enter)");
            int cvv=sc.nextInt();
            sc.nextLine();
            if(cvv!=0){
                newRegisteredUsers.setCvv(cvv);
            }

            System.out.println("Please enter the new card provider:(Enter)");
            String cardProvider=sc.nextLine();
            if(!cardProvider.isEmpty()){
                newRegisteredUsers.setCardProvider(cardProvider);
            }

            System.out.println("Please enter the new user type:(Enter)");
            String userType=sc.nextLine();
            if(!userType.isEmpty()){
                newRegisteredUsers.setUserType(userType);
            }
            
            sc.close();
        }
    }
}
