import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {
    ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact){
        contacts.add(contact);
        System.out.println("Contact added");
    }

    public void displayContacts(){
        if(contacts.isEmpty()){
            System.out.println("No contacts available.");
        } else {
            for (Contact contact : contacts) {
                System.out.println(contact);
            }
        }
    }
    public void editContact(String firstName, String lastName, Scanner scanner) {
        boolean found = false;

        for (Contact contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(firstName)
                    && contact.getLastName().equalsIgnoreCase(lastName)) {

                System.out.println("Contact found. Enter new details:");

                System.out.print("New Phone Number: ");
                contact.setPhoneNumber(scanner.nextLine());

                System.out.print("New Email: ");
                contact.setEmail(scanner.nextLine());

                System.out.print("New Address: ");
                contact.setAddress(scanner.nextLine());

                System.out.print("New City: ");
                contact.setCity(scanner.nextLine());

                System.out.print("New State: ");
                contact.setState(scanner.nextLine());

                System.out.print("New Zip Code: ");
                contact.setZipCode(scanner.nextLine());

                System.out.println("Contact updated successfully.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Contact not found.");
        }
    }
    public void deleteContact(String firstName, String lastName, Scanner scanner) {
        boolean found = false;

        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);

            if (contact.getFirstName().equalsIgnoreCase(firstName)
                    && contact.getLastName().equalsIgnoreCase(lastName)) {

                contacts.remove(i);
                found = true;
                System.out.println("Contact deleted successfully.");
                break;
            }
        }

        if (!found) {
            System.out.println("Contact not found.");
        }
    }

}