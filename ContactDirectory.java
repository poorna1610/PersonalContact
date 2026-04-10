import java.util.ArrayList;
import java.util.Scanner;

// Contact class
class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    void display() {
        System.out.println("Name: " + name + ", Phone: " + phone);
    }
}

// Main class
public class ContactDirectory {

    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add contact
    public static void addContact() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        contacts.add(new Contact(name, phone));
        System.out.println("Contact added successfully!\n");
    }

    // View all contacts
    public static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.\n");
            return;
        }

        System.out.println("\n--- Contact List ---");
        for (Contact c : contacts) {
            c.display();
        }
        System.out.println();
    }

    // Search contact
    public static void searchContact() {
        System.out.print("Enter name to search: ");
        String search = sc.nextLine();

        boolean found = false;

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(search)) {
                c.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found.\n");
        }
    }

    // Update contact
    public static void updateContact() {
        System.out.print("Enter name to update: ");
        String search = sc.nextLine();

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(search)) {
                System.out.print("Enter new phone number: ");
                c.phone = sc.nextLine();
                System.out.println("Contact updated!\n");
                return;
            }
        }

        System.out.println("Contact not found.\n");
    }

    // Delete contact
    public static void deleteContact() {
        System.out.print("Enter name to delete: ");
        String search = sc.nextLine();

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(search)) {
                contacts.remove(c);
                System.out.println("Contact deleted!\n");
                return;
            }
        }

        System.out.println("Contact not found.\n");
    }

    // Main menu
    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("===== Contact Directory =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1: addContact(); break;
                case 2: viewContacts(); break;
                case 3: searchContact(); break;
                case 4: updateContact(); break;
                case 5: deleteContact(); break;
                case 6: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!\n");
            }

        } while (choice != 6);
    }
}