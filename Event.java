public class Event {
    private String eventId;
    private String title;
    private String date;
    private String venue;
    private int capacity;
    private int registeredCount;
    private String status; // ONGOING, UPCOMING, COMPLETED

    public Event(String eventId, String title, String date, String venue, int capacity, String status) {
        this.eventId = eventId;
        this.title = title;
        this.date = date;
        this.venue = venue;
        this.capacity = capacity;
        this.registeredCount = 0;
        this.status = status.toUpperCase();
    }

    public String getEventId() {
        return eventId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getRegisteredCount() {
        return registeredCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status.toUpperCase();
    }

    public boolean isFull() {
        return registeredCount >= capacity;
    }

    public void incrementRegistration() {
        if (!isFull()) {
            registeredCount++;
        }
    }

    public void decrementRegistration() {
        if (registeredCount > 0) {
            registeredCount--;
        }
    }

    @Override
    public String toString() {
        return "ID: " + eventId + " | Title: " + title + " | Date: " + date + 
               " | Venue: " + venue + " | Status: " + status + 
               " | Seats Left: " + (capacity - registeredCount) + "/" + capacity;
    }
}
