import java.util.Scanner;

class Contact {
    String name;
    String phoneNumber;

    public Contact(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
}

class Directory {
    Contact[] contacts;
    int count;

    public Directory(int size) {
        contacts = new Contact[size];
        count = 0;
    }

    public void addContact(String name, String phone) {
        if (count == contacts.length) {
            System.out.println("Directory is full!");
            return;
        }
        contacts[count++] = new Contact(name, phone);
        System.out.println("Contact added successfully");
    }

    public void searchContact(String name) {
        for (int i = 0; i < count; i++) {
            if (contacts[i].name.equalsIgnoreCase(name)) {
                System.out.println("Name: " + contacts[i].name);
                System.out.println("Phone: " + contacts[i].phoneNumber);
                return;
            }
        }
        System.out.println("Contact not found");
    }

    public void deleteContact(String name) {
        for (int i = 0; i < count; i++) {
            if (contacts[i].name.equalsIgnoreCase(name)) {
                for (int j = i; j < count - 1; j++) {
                    contacts[j] = contacts[j + 1];
                }
                contacts[count - 1] = null;
                count--;
                System.out.println("Contact deleted successfully");
                return;
            }
        }
        System.out.println("Contact not found");
    }

    public void displayContacts() {
        if (count == 0) {
            System.out.println("No contacts available");
            return;
        }

        System.out.println("\nAll Contacts:");
        for (int i = 0; i < count; i++) {
            System.out.println("Name: " + contacts[i].name +
                               ", Phone: " + contacts[i].phoneNumber);
        }
    }
}

public class project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Directory directory = new Directory(10);

        int choice;

        do {
            System.out.println("\n--- Contact Directory Menu ---");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone number: ");
                    String phone = sc.nextLine();
                    directory.addContact(name, phone);
                    break;

                case 2:
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();
                    directory.searchContact(searchName);
                    break;

                case 3:
                    System.out.print("Enter name to delete: ");
                    String deleteName = sc.nextLine();
                    directory.deleteContact(deleteName);
                    break;

                case 4:
                    directory.displayContacts();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}