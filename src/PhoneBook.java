import java.util.*;
import java.util.stream.Collectors;

public class PhoneBook {

    void addContact(Contact newContact,Map<String, Contact> database){
        database.put(newContact.getEmail(),newContact);
        System.out.println("Contact successfully added");
        System.out.println("-------------------------------------");
    }

    void outputAllContacts(Map<String,Contact> database) {
        if (database.isEmpty()) {
            System.out.println("Currently no Contacts in the Phonebook\n");
        } else {
            for (Map.Entry<String, Contact> entry : database.entrySet()) {
                System.out.println("-------------------------------------\n"+entry.getValue());
            }
        }
    }

    void searchForValue(Map<String,Contact> database, String input) {
        String q = input.trim();

        List<Contact> matches = database.values().stream()
                .filter(c -> c.getName().equalsIgnoreCase(q)
                        || c.getSurname().equalsIgnoreCase(q)
                        || c.getEmail().equalsIgnoreCase(q))
                .collect(Collectors.toList());

        if (matches.isEmpty()) {
            System.out.println("No contacts found for: " + input);
        } else {
            System.out.println("Found " + matches.size() + " contact(s):");
            matches.forEach(System.out::println);
        }
    }
    void deleteContact(Map<String,Contact> database,String key){
        boolean exits = database.keySet().stream().anyMatch(k -> k.equalsIgnoreCase(key));
        if(exits){
            database.keySet().removeIf(k-> k.equalsIgnoreCase(key));
            System.out.println("Deleted");
        } else{
            System.out.println("No such Contact");
        }
    }

    void sortContacts(Map<String,Contact> database, String input){
        switch (input) {
            case "1":
                Map<String, Contact> sortedByName = database.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparing(c -> c.getName().toLowerCase())))
                        .collect(Collectors.toMap(
                                Map.Entry ::getKey,
                                Map.Entry ::getValue,
                                (oldValue, newValue) -> oldValue,
                                LinkedHashMap::new
                        ));
                for(Map.Entry<String, Contact> entry :sortedByName.entrySet()){
                    System.out.println("-------------------------------------\n" + entry.getValue());
                }
                break;
            case "2":
                Map<String,Contact> sortedBySurname = database.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparing(c-> c.getSurname().toLowerCase())))
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry ::getValue,
                                (oldValue, newValue) -> oldValue,
                                LinkedHashMap::new
                        ));
                for(Map.Entry<String, Contact> entry :sortedBySurname.entrySet()){
                    System.out.println("-------------------------------------\n" + entry.getValue());
                }
                break;
            case "3":
                Map<String,Contact> sortedByEmail = database.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparing(c -> c.getEmail().toLowerCase())))
                        .collect(Collectors.toMap(
                                Map.Entry ::getKey,
                                Map.Entry ::getValue,
                                (oldValue, newValue) -> oldValue,
                                LinkedHashMap::new
                        ));
                for(Map.Entry<String, Contact> entry : sortedByEmail.entrySet()){
                    System.out.println("-------------------------------------\n" + entry.getValue());
                } break;
        }
    }



    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        Map<String,Contact> database = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello to Version 2.0 of the Phonebook");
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
                        database.put(newContact.getEmail(),newContact);
                        break;
                    } else { break;}
                case "2":
                    phoneBook.outputAllContacts(database);
                    break;
                case "3":
                    System.out.println("Input a Name/Surname/Email you are looking for");
                    inputData = sc.nextLine();
                    phoneBook.searchForValue(database,inputData);
                    break;
                case "4":
                    System.out.println("Input the Contact you want to delete");
                    inputData = sc.nextLine();
                    phoneBook.deleteContact(database,inputData);
                    break;
                case "5":
                    System.out.println("By which value do you want to sort the Contacts?\n Name - 1 ; Surname - 2 ; Email - 3");
                    inputData = sc.nextLine();
                    phoneBook.sortContacts(database,inputData);
                    break;
                case "6":
                    System.out.println("Phonebook closed");
                    sc.close();
                    break;

            }

        } while (!choice.equals("6"));


    }


}