import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AddressBook addressBook = new AddressBook();

        boolean running = true;

        while (running) {
            System.out.println("\nAddress Book Menu:");
            System.out.println("1. Add Contact");
            System.out.println("2. Display Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter First name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter Last name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Enter phone number: ");
                    String phoneNumber = scanner.nextLine();

                    System.out.print("Enter email address: ");
                    String emailAddress = scanner.nextLine();

                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();

                    System.out.print("Enter City: ");
                    String city = scanner.nextLine();

                    System.out.print("Enter State: ");
                    String state = scanner.nextLine();

                    System.out.print("Enter Zip Code: ");
                    String zipCode = scanner.nextLine();

                    Contact contact = new Contact(
                            firstName, lastName, phoneNumber,
                            emailAddress, address, city, state, zipCode
                    );
                    addressBook.addContact(contact);
                    break;

                case 2:
                    addressBook.displayContacts();
                    break;

                case 3:
                    System.out.print("Enter First Name to edit: ");
                    String editFirst = scanner.nextLine();

                    System.out.print("Enter Last Name to edit: ");
                    String editLast = scanner.nextLine();

                    addressBook.editContact(editFirst, editLast, scanner);
                    break;

                case 4:
                    System.out.print("Enter First Name to edit: ");
                    String deleteFirst = scanner.nextLine();

                    System.out.print("Enter Last Name to edit: ");
                    String deleteLast = scanner.nextLine();

                    addressBook.deleteContact(deleteFirst, deleteLast, scanner);
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting Address Book.");
                    break;



                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }
}
