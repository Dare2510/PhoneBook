import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PhoneBook {

    void addContact(String input,List<String> dataBase){
        dataBase.add(input);
        System.out.println("Contact successfully added");
        System.out.println("-------------------------------------"); }

    void outputAllContacts(List<String> database) {
        if (database.isEmpty()) {
            System.out.println("Currently no Contacts in the Phonebook\n");
        } else {
            for(String s: database){
                System.out.println(s);
                System.out.println("------------------");
            }
        }
    }

    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        List<String> database = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Hello to Version 1.0 of the Phonebook");
        System.out.println("-------------------------------------");
        String choice;

        do { System.out.println("Menu");
            System.out.println("-------------------------------------");
            System.out.println("1-Add Contact");
            System.out.println("2-Show all Contacts");
            System.out.println("3-End");
            choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Enter Contact: Name-Surname-Phone number");
                    String newContact = sc.nextLine();
                    phoneBook.addContact(newContact, database);
                    break;

                case "2":
                    phoneBook.outputAllContacts(database);
                    break;

                case "3":
                    System.out.println("Phonebook closed");
                    sc.close(); break;
            }
        }
        while (!choice.equals("3")); } }