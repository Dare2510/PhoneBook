import java.sql.SQLException;
import java.util.*;


public class PhoneBook {

    public static void main(String[] args) throws SQLException {
        Database contactBook = new Database();
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello to Version 4.0 of the Contact book");
        System.out.println("-------------------------------------");
        String choice;
        do {

            System.out.println("Menu");
            System.out.println("-------------------------------------");
            System.out.println("1-Add Contact");
            System.out.println("2-Show all Contacts");
            System.out.println("3-Search Contact");
            System.out.println("4-Delete Contact");
            System.out.println("5-Sort Contact");
            System.out.println("6-End");
            choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("Enter Contact: Name Surname Email");
                    String inputData = sc.nextLine();
                    Contact newContact = new Contact();
                    if(newContact.splitContact(inputData)) {
                        contactBook.insertContact(newContact);
                        break;
                    } else { break;}
                case "2":
                    contactBook.outputFromDatabase();
                    break;
                case "3":
                    System.out.println("Input a Name/Surname/Email you are looking for");
                    inputData = sc.nextLine();
                    contactBook.searchContact(inputData);
                    break;
                case "4":
                    System.out.println("Input the Contact you want to delete");
                    inputData = sc.nextLine();
                    contactBook.searchContact(inputData);
                    System.out.println("Please input the Email from the Contact you want to delete");
                    inputData = sc.nextLine().toUpperCase();
                    contactBook.deleteContact(inputData);
                    break;
                case "5":
                    contactBook.sortContacts();
                    break;
                case "6":
                    contactBook.close();
                    sc.close();
                    System.out.println("Phonebook closed");
                    break;

            }

        } while (!choice.equals("6"));


    }


}
