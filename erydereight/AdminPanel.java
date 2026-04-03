package erydereight;

import java.util.Scanner;

public class AdminPanel {
    
    public void userManagementOptions(){
        int choose;
        RentalService rental=new RentalService();
        BikeService bike=new BikeService();
        Scanner sc=new Scanner(System.in);
        UserService user=new UserService();
        System.out.println("Welcome to E-Ryder Admininstrator Panel.\n" + 
                        "What doyouwant to do?\n" + 
                        "1.Add New Users\n" + 
                        "2.View Registered Users\n" + 
                        "3.Remove Registered Users\n" + 
                        "4.Update Registered Users\n" + 
                        "5.Demo the Bike Rental System\n"+
                        "6.ViewSystem Logs\n"+
                        "7.ManagePending Bike Requests\n"+
                        "8.Exit");

        choose=sc.nextInt();
        sc.nextLine();

        switch (choose) {
            case 1:
                user.addNewUsers();
                userManagementOptions();
                break;
            case 2:
                user.viewRegisteredUsers();
                userManagementOptions();
                break;
            case 3:
                user.removeRegisteredUsers();
                userManagementOptions();
                break;
            case 4:
                user.updateRegisteredUsers();
                userManagementOptions();
                break;
            case 5:
                rental.rentalWork();
                userManagementOptions();
                break;
            case 6:
                System.out.println("System Logs:");
                bike.viewSystemLogs();
                userManagementOptions();
                break;

            case 7:
                user.find();
                userManagementOptions();
                break;
            case 8:
                System.out.println("Exiting Admin Panel. Goodbye!");
                break;
            default:
                System.out.println("Invalid choice. Please try again");
                userManagementOptions();
                break;
            }
        
        sc.close();

        
    }
    
}

