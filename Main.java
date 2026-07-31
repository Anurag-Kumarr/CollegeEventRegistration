import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static EventService service = new EventService();

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   🎓 COLLEGE EVENT REGISTRATION SYSTEM 🎓");
        System.out.println("==================================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            System.out.print("Select Menu Option (1-4): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleStudentMenu();
                    break;
                case "2":
                    handleEventMenu();
                    break;
                case "3":
                    handleRegistrationMenu();
                    break;
                case "4":
                    running = false;
                    System.out.println("\nThank you for using College Event Registration System. Goodbye! 👋");
                    break;
                default:
                    System.out.println("⚠️ Invalid choice! Please enter a number between 1 and 4.");
                    break;
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("--------------------------------------------------");
        System.out.println("📌 MAIN MENU");
        System.out.println("--------------------------------------------------");
        System.out.println("1. 👤 Student Management (CRUD)");
        System.out.println("2. 📅 Event Management (CRUD & Views)");
        System.out.println("3. 🎟️ Event Registrations");
        System.out.println("4. 🚪 Exit");
        System.out.println("--------------------------------------------------");
    }

    // ==========================================
    // 👤 STUDENT SUB-MENU
    // ==========================================
    private static void handleStudentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- 👤 STUDENT MANAGEMENT ---");
            System.out.println("1. Add New Student (Create)");
            System.out.println("2. View All Students (Read)");
            System.out.println("3. Search Student by ID (Read)");
            System.out.println("4. Update Student Details (Update)");
            System.out.println("5. Delete Student (Delete)");
            System.out.println("6. ⬅️ Back to Main Menu");
            System.out.print("Enter choice (1-6): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter Student ID (e.g. S103): ");
                    String sId = scanner.nextLine().trim();
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine().trim();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine().trim();
                    service.addStudent(sId, name, dept, email);
                    break;

                case "2":
                    service.listAllStudents();
                    break;

                case "3":
                    System.out.print("Enter Student ID to search: ");
                    String searchId = scanner.nextLine().trim();
                    service.displayStudentDetails(searchId);
                    break;

                case "4":
                    System.out.print("Enter Student ID to update: ");
                    String upId = scanner.nextLine().trim();
                    System.out.print("Enter New Name (leave blank to keep unchanged): ");
                    String newName = scanner.nextLine().trim();
                    System.out.print("Enter New Department (leave blank to keep unchanged): ");
                    String newDept = scanner.nextLine().trim();
                    System.out.print("Enter New Email (leave blank to keep unchanged): ");
                    String newEmail = scanner.nextLine().trim();
                    service.updateStudent(upId, newName, newDept, newEmail);
                    break;

                case "5":
                    System.out.print("Enter Student ID to delete: ");
                    String delId = scanner.nextLine().trim();
                    service.deleteStudent(delId);
                    break;

                case "6":
                    back = true;
                    break;

                default:
                    System.out.println("⚠️ Invalid option!");
                    break;
            }
        }
    }

    // ==========================================
    // 📅 EVENT SUB-MENU
    // ==========================================
    private static void handleEventMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- 📅 EVENT MANAGEMENT ---");
            System.out.println("1. Add New Event (Create)");
            System.out.println("2. View All Existing Events (Read)");
            System.out.println("3. View Ongoing Events 🟢");
            System.out.println("4. View Upcoming Events 🚀");
            System.out.println("5. View Completed Events 🏁");
            System.out.println("6. Search Event by ID (Read)");
            System.out.println("7. Update Event Details (Update)");
            System.out.println("8. Delete Event (Delete)");
            System.out.println("9. ⬅️ Back to Main Menu");
            System.out.print("Enter choice (1-9): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter Event ID (e.g. E105): ");
                    String eId = scanner.nextLine().trim();
                    System.out.print("Enter Event Title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Enter Event Date (YYYY-MM-DD): ");
                    String date = scanner.nextLine().trim();
                    System.out.print("Enter Venue: ");
                    String venue = scanner.nextLine().trim();
                    System.out.print("Enter Capacity: ");
                    int cap = 0;
                    try {
                        cap = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️ Invalid capacity number!");
                        break;
                    }
                    System.out.print("Enter Status (ONGOING / UPCOMING / COMPLETED): ");
                    String status = scanner.nextLine().trim();
                    if (status.isEmpty()) status = "UPCOMING";
                    service.addEvent(eId, title, date, venue, cap, status);
                    break;

                case "2":
                    service.listAllEvents();
                    break;

                case "3":
                    service.listEventsByStatus("ONGOING");
                    break;

                case "4":
                    service.listEventsByStatus("UPCOMING");
                    break;

                case "5":
                    service.listEventsByStatus("COMPLETED");
                    break;

                case "6":
                    System.out.print("Enter Event ID to search: ");
                    String searchEId = scanner.nextLine().trim();
                    service.displayEventDetails(searchEId);
                    break;

                case "7":
                    System.out.print("Enter Event ID to update: ");
                    String upEId = scanner.nextLine().trim();
                    System.out.print("Enter New Title (leave blank to keep unchanged): ");
                    String newTitle = scanner.nextLine().trim();
                    System.out.print("Enter New Date (leave blank to keep unchanged): ");
                    String newDate = scanner.nextLine().trim();
                    System.out.print("Enter New Venue (leave blank to keep unchanged): ");
                    String newVenue = scanner.nextLine().trim();
                    System.out.print("Enter New Capacity (leave blank to keep unchanged): ");
                    String capInput = scanner.nextLine().trim();
                    Integer newCap = null;
                    if (!capInput.isEmpty()) {
                        try {
                            newCap = Integer.parseInt(capInput);
                        } catch (NumberFormatException e) {
                            System.out.println("⚠️ Invalid capacity number, keeping unchanged.");
                        }
                    }
                    System.out.print("Enter New Status (ONGOING / UPCOMING / COMPLETED) (leave blank to keep unchanged): ");
                    String newStatus = scanner.nextLine().trim();
                    service.updateEvent(upEId, newTitle, newDate, newVenue, newCap, newStatus);
                    break;

                case "8":
                    System.out.print("Enter Event ID to delete: ");
                    String delEId = scanner.nextLine().trim();
                    service.deleteEvent(delEId);
                    break;

                case "9":
                    back = true;
                    break;

                default:
                    System.out.println("⚠️ Invalid option!");
                    break;
            }
        }
    }

    // ==========================================
    // 🎟️ REGISTRATION SUB-MENU
    // ==========================================
    private static void handleRegistrationMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- 🎟️ EVENT REGISTRATION MANAGEMENT ---");
            System.out.println("1. Register Student for Event");
            System.out.println("2. View Events Registered by a Student");
            System.out.println("3. View Attendees for an Event");
            System.out.println("4. Cancel Registration");
            System.out.println("5. ⬅️ Back to Main Menu");
            System.out.print("Enter choice (1-5): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter Student ID: ");
                    String sId = scanner.nextLine().trim();
                    System.out.print("Enter Event ID: ");
                    String eId = scanner.nextLine().trim();
                    service.registerStudentForEvent(sId, eId);
                    break;

                case "2":
                    System.out.print("Enter Student ID: ");
                    String searchSId = scanner.nextLine().trim();
                    service.viewStudentRegistrations(searchSId);
                    break;

                case "3":
                    System.out.print("Enter Event ID: ");
                    String searchEId = scanner.nextLine().trim();
                    service.viewEventAttendees(searchEId);
                    break;

                case "4":
                    System.out.print("Enter Registration ID to cancel (e.g. REG1001): ");
                    String regId = scanner.nextLine().trim();
                    service.cancelRegistration(regId);
                    break;

                case "5":
                    back = true;
                    break;

                default:
                    System.out.println("⚠️ Invalid option!");
                    break;
            }
        }
    }
}
