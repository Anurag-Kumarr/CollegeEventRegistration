import java.util.ArrayList;

public class EventService {
    private ArrayList<Student> students;
    private ArrayList<Event> events;
    private ArrayList<Registration> registrations;
    private int registrationCounter;

    public EventService() {
        students = new ArrayList<>();
        events = new ArrayList<>();
        registrations = new ArrayList<>();
        registrationCounter = 1000;

        // Seed initial sample data following the constraint (1 letter + 3 digits)
        seedSampleData();
    }

    private void seedSampleData() {
        events.add(new Event("E101", "Hackathon 2026", "2026-07-31", "Auditorium A", 50, "ONGOING"));
        events.add(new Event("E102", "Robotics Workshop", "2026-08-20", "Lab 3", 30, "UPCOMING"));
        events.add(new Event("E103", "Cultural Fest", "2026-09-01", "Main Ground", 200, "UPCOMING"));
        events.add(new Event("E104", "AI & ML Seminar", "2026-07-15", "Hall B", 40, "COMPLETED"));

        students.add(new Student("S101", "Rahul Sharma", "Computer Science", "rahul@college.edu"));
        students.add(new Student("S102", "Priya Patel", "Information Technology", "priya@college.edu"));
    }

    // ==========================================
    // 🛡️ VALIDATION HELPER METHODS
    // ==========================================

    // Constraint: Student ID must start with 1 letter followed by 3 numbers (e.g. S101, A001)
    public boolean isValidStudentId(String id) {
        return id != null && id.matches("^[A-Za-z]\\d{3}$");
    }

    public boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }


    // ==========================================
    // 👤 STUDENT CRUD OPERATIONS
    // ==========================================

    // CREATE Student
    public boolean addStudent(String id, String name, String dept, String email) {
        // Constraint Check 1: Format (1 letter + 3 numbers)
        if (!isValidStudentId(id)) {
            System.out.println("❌ ERROR: Student registration failed!");
            System.out.println("   Reason: Student ID '" + id + "' is invalid.");
            System.out.println("   Format Constraint: Must start with 1 letter followed by 3 numbers (e.g. S101, A001).");
            return false;
        }

        // Constraint Check 2: Name non-empty
        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ ERROR: Student registration failed!");
            System.out.println("   Reason: Student name cannot be empty.");
            return false;
        }

        // Constraint Check 3: Email format
        if (!isValidEmail(email)) {
            System.out.println("❌ ERROR: Student registration failed!");
            System.out.println("   Reason: Email '" + email + "' is invalid. Example format: student@college.edu");
            return false;
        }

        // Constraint Check 4: Duplicate ID check
        if (findStudentById(id) != null) {
            System.out.println("❌ ERROR: Student registration failed!");
            System.out.println("   Reason: Student ID '" + id + "' already exists in the system.");
            return false;
        }

        students.add(new Student(id.toUpperCase(), name, dept, email));
        System.out.println("✅ Success: Student '" + name + "' (" + id.toUpperCase() + ") registered successfully!");
        return true;
    }

    // READ All Students
    public void listAllStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ Notice: No students found in the system.");
            return;
        }
        System.out.println("\n--- 📋 All Registered Students ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // READ Student by ID
    public Student findStudentById(String id) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public void displayStudentDetails(String id) {
        if (!isValidStudentId(id)) {
            System.out.println("❌ ERROR: Student lookup failed!");
            System.out.println("   Reason: Student ID '" + id + "' is invalid. Format: 1 letter + 3 numbers (e.g. S101).");
            return;
        }

        Student s = findStudentById(id);
        if (s == null) {
            System.out.println("❌ ERROR: Student lookup failed!");
            System.out.println("   Reason: No student found with ID '" + id + "'.");
            return;
        }
        System.out.println("\n--- Student Details ---");
        System.out.println(s);
    }

    // UPDATE Student
    public boolean updateStudent(String id, String newName, String newDept, String newEmail) {
        if (!isValidStudentId(id)) {
            System.out.println("❌ ERROR: Student update failed!");
            System.out.println("   Reason: Invalid Student ID format. Format: 1 letter + 3 numbers (e.g. S101).");
            return false;
        }

        Student s = findStudentById(id);
        if (s == null) {
            System.out.println("❌ ERROR: Student update failed!");
            System.out.println("   Reason: Student ID '" + id + "' does not exist.");
            return false;
        }

        if (newName != null && !newName.trim().isEmpty()) s.setName(newName.trim());
        if (newDept != null && !newDept.trim().isEmpty()) s.setDepartment(newDept.trim());
        if (newEmail != null && !newEmail.trim().isEmpty()) {
            if (!isValidEmail(newEmail.trim())) {
                System.out.println("⚠️ Warning: Invalid email format. Email was not updated.");
            } else {
                s.setEmail(newEmail.trim());
            }
        }

        System.out.println("✅ Success: Student details updated for ID '" + id + "'.");
        return true;
    }

    // DELETE Student
    public boolean deleteStudent(String id) {
        if (!isValidStudentId(id)) {
            System.out.println("❌ ERROR: Student deletion failed!");
            System.out.println("   Reason: Invalid Student ID format. Format: 1 letter + 3 numbers (e.g. S101).");
            return false;
        }

        Student s = findStudentById(id);
        if (s == null) {
            System.out.println("❌ ERROR: Student deletion failed!");
            System.out.println("   Reason: Student ID '" + id + "' does not exist.");
            return false;
        }

        // Remove all registrations of this student
        ArrayList<Registration> toRemove = new ArrayList<>();
        for (Registration r : registrations) {
            if (r.getStudentId().equalsIgnoreCase(id)) {
                toRemove.add(r);
                Event e = findEventById(r.getEventId());
                if (e != null) e.decrementRegistration();
            }
        }
        registrations.removeAll(toRemove);
        students.remove(s);

        System.out.println("✅ Success: Student ID '" + id + "' and their registrations deleted successfully.");
        return true;
    }


    // ==========================================
    // 📅 EVENT CRUD & STATUS OPERATIONS
    // ==========================================

    // CREATE Event
    public boolean addEvent(String id, String title, String date, String venue, int capacity, String status) {
        if (findEventById(id) != null) {
            System.out.println("❌ ERROR: Event creation failed!");
            System.out.println("   Reason: Event ID '" + id + "' already exists.");
            return false;
        }
        events.add(new Event(id, title, date, venue, capacity, status));
        System.out.println("✅ Success: Event '" + title + "' (" + id + ") created successfully!");
        return true;
    }

    // READ All Events
    public void listAllEvents() {
        if (events.isEmpty()) {
            System.out.println("⚠️ Notice: No events available.");
            return;
        }
        System.out.println("\n--- 🎟️ All Existing Events ---");
        for (Event e : events) {
            System.out.println(e);
        }
    }

    // READ Filtered Events by Status
    public void listEventsByStatus(String targetStatus) {
        boolean found = false;
        System.out.println("\n--- 📅 Events with Status: [" + targetStatus.toUpperCase() + "] ---");
        for (Event e : events) {
            if (e.getStatus().equalsIgnoreCase(targetStatus)) {
                System.out.println(e);
                found = true;
            }
        }
        if (!found) {
            System.out.println("⚠️ Notice: No events found with status '" + targetStatus.toUpperCase() + "'.");
        }
    }

    // READ Event by ID
    public Event findEventById(String id) {
        for (Event e : events) {
            if (e.getEventId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }

    public void displayEventDetails(String id) {
        Event e = findEventById(id);
        if (e == null) {
            System.out.println("❌ ERROR: Event lookup failed!");
            System.out.println("   Reason: Event ID '" + id + "' does not exist in the system.");
            return;
        }
        System.out.println("\n--- Event Details ---");
        System.out.println(e);
    }

    // UPDATE Event
    public boolean updateEvent(String id, String newTitle, String newDate, String newVenue, Integer newCapacity, String newStatus) {
        Event e = findEventById(id);
        if (e == null) {
            System.out.println("❌ ERROR: Event update failed!");
            System.out.println("   Reason: Event ID '" + id + "' does not exist.");
            return false;
        }

        if (newTitle != null && !newTitle.trim().isEmpty()) e.setTitle(newTitle.trim());
        if (newDate != null && !newDate.trim().isEmpty()) e.setDate(newDate.trim());
        if (newVenue != null && !newVenue.trim().isEmpty()) e.setVenue(newVenue.trim());
        if (newCapacity != null && newCapacity > 0) {
            if (newCapacity < e.getRegisteredCount()) {
                System.out.println("⚠️ Warning: New capacity cannot be smaller than current registered attendees (" + e.getRegisteredCount() + ").");
            } else {
                e.setCapacity(newCapacity);
            }
        }
        if (newStatus != null && !newStatus.trim().isEmpty()) e.setStatus(newStatus.trim());

        System.out.println("✅ Success: Event '" + id + "' updated successfully!");
        return true;
    }

    // DELETE Event
    public boolean deleteEvent(String id) {
        Event e = findEventById(id);
        if (e == null) {
            System.out.println("❌ ERROR: Event deletion failed!");
            System.out.println("   Reason: Event ID '" + id + "' does not exist.");
            return false;
        }

        // Remove registrations for this event
        ArrayList<Registration> toRemove = new ArrayList<>();
        for (Registration r : registrations) {
            if (r.getEventId().equalsIgnoreCase(id)) {
                toRemove.add(r);
            }
        }
        registrations.removeAll(toRemove);
        events.remove(e);

        System.out.println("✅ Success: Event ID '" + id + "' and its registrations deleted successfully.");
        return true;
    }


    // ==========================================
    // 🎟️ REGISTRATION & ATTENDEES OPERATIONS
    // ==========================================

    public void registerStudentForEvent(String studentId, String eventId) {
        // Validation Check 1: Student ID Format constraint
        if (!isValidStudentId(studentId)) {
            System.out.println("❌ ERROR: Registration Failed!");
            System.out.println("   Reason: Student ID '" + studentId + "' is invalid. Format: 1 letter + 3 numbers (e.g. S101, A001).");
            return;
        }

        // Validation Check 2: Student exists?
        Student student = findStudentById(studentId);
        if (student == null) {
            System.out.println("❌ ERROR: Registration Failed!");
            System.out.println("   Reason: Student ID '" + studentId + "' does not exist in the system.");
            return;
        }

        // Validation Check 3: Event exists?
        Event event = findEventById(eventId);
        if (event == null) {
            System.out.println("❌ ERROR: Registration Failed!");
            System.out.println("   Reason: Event ID '" + eventId + "' does not exist in the system.");
            return;
        }

        // Validation Check 4: Is event completed?
        if (event.getStatus().equalsIgnoreCase("COMPLETED")) {
            System.out.println("❌ ERROR: Registration Failed!");
            System.out.println("   Reason: Event '" + event.getTitle() + "' is already COMPLETED.");
            return;
        }

        // Validation Check 5: Is event full?
        if (event.isFull()) {
            System.out.println("❌ ERROR: Registration Failed!");
            System.out.println("   Reason: Event '" + event.getTitle() + "' is FULL (0 seats left).");
            return;
        }

        // Validation Check 6: Already registered?
        for (Registration r : registrations) {
            if (r.getStudentId().equalsIgnoreCase(studentId) && r.getEventId().equalsIgnoreCase(eventId)) {
                System.out.println("❌ ERROR: Registration Failed!");
                System.out.println("   Reason: Student '" + student.getName() + "' is ALREADY registered for event '" + event.getTitle() + "'.");
                return;
            }
        }

        registrationCounter++;
        String regId = "REG" + registrationCounter;
        Registration newRegistration = new Registration(regId, studentId.toUpperCase(), eventId);
        registrations.add(newRegistration);
        event.incrementRegistration();

        System.out.println("🎉 Success: Registration complete! Registration ID: " + regId);
    }

    public void cancelRegistration(String regId) {
        Registration toRemove = null;
        for (Registration r : registrations) {
            if (r.getRegistrationId().equalsIgnoreCase(regId)) {
                toRemove = r;
                break;
            }
        }

        if (toRemove == null) {
            System.out.println("❌ ERROR: Cancellation Failed!");
            System.out.println("   Reason: Registration ID '" + regId + "' does not exist.");
            return;
        }

        Event event = findEventById(toRemove.getEventId());
        if (event != null) {
            event.decrementRegistration();
        }

        registrations.remove(toRemove);
        System.out.println("✅ Success: Registration '" + regId + "' cancelled successfully!");
    }

    public void viewStudentRegistrations(String studentId) {
        if (!isValidStudentId(studentId)) {
            System.out.println("❌ ERROR: Lookup Failed!");
            System.out.println("   Reason: Student ID '" + studentId + "' is invalid. Format: 1 letter + 3 numbers (e.g. S101).");
            return;
        }

        Student student = findStudentById(studentId);
        if (student == null) {
            System.out.println("❌ ERROR: Lookup Failed!");
            System.out.println("   Reason: Student ID '" + studentId + "' does not exist.");
            return;
        }

        System.out.println("\n--- Events Registered by " + student.getName() + " (" + student.getStudentId() + ") ---");
        boolean found = false;
        for (Registration r : registrations) {
            if (r.getStudentId().equalsIgnoreCase(studentId)) {
                Event event = findEventById(r.getEventId());
                if (event != null) {
                    System.out.println("Reg ID: " + r.getRegistrationId() + " | Event: " + event.getTitle() + 
                                       " | Date: " + event.getDate() + " | Status: " + event.getStatus());
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("⚠️ Notice: No registered events found for student '" + student.getName() + "'.");
        }
    }

    public void viewEventAttendees(String eventId) {
        Event event = findEventById(eventId);
        if (event == null) {
            System.out.println("❌ ERROR: Lookup Failed!");
            System.out.println("   Reason: Event ID '" + eventId + "' does not exist in the system.");
            return;
        }

        System.out.println("\n--- Attendees for Event: " + event.getTitle() + " (" + eventId + ") ---");
        boolean found = false;
        for (Registration r : registrations) {
            if (r.getEventId().equalsIgnoreCase(eventId)) {
                Student s = findStudentById(r.getStudentId());
                if (s != null) {
                    System.out.println("Reg ID: " + r.getRegistrationId() + " | " + s);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("⚠️ Notice: No students registered for event '" + event.getTitle() + "' yet.");
        }
    }
}
