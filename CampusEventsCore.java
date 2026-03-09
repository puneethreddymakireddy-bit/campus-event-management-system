import java.util.*;

interface Registrable {
    boolean register(String participantName);
    boolean canRegister();
}

abstract class Event implements Comparable<Event>, Registrable {
    private static int totalEvents = 0;
    private final int id;
    private String name;
    private String date;
    private String venue;
    private int capacity;
    private int registered;

    public Event(int id, String name, String date, String venue, int capacity) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.capacity = capacity;
        this.registered = 0;
        totalEvents++;
    }

    public Event(Event other) {
        this.id = other.id;
        this.name = other.name;
        this.date = other.date;
        this.venue = other.venue;
        this.capacity = other.capacity;
        this.registered = other.registered;
    }

    public final int getId() { return id; }
    public String getName() { return name; }
    public String getDate() { return date; }
    public String getVenue() { return venue; }
    public int getCapacity() { return capacity; }
    public int getRegistered() { return registered; }
    public void setName(String name) { this.name = name; }
    public void setDate(String date) { this.date = date; }
    public void setVenue(String venue) { this.venue = venue; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public static int getTotalEvents() { return totalEvents; }
    public static void decrementTotal() { if (totalEvents>0) totalEvents--; }

    public boolean registerParticipant() {
        if (registered < capacity) { registered++; return true; }
        return false;
    }

    public boolean registerParticipant(int count) {
        if (registered + count <= capacity) { registered += count; return true; }
        return false;
    }

    @Override
    public boolean register(String participantName) { return registerParticipant(); }

    @Override
    public boolean canRegister() { return registered < capacity; }

    @Override
    public int compareTo(Event other) { return this.name.compareToIgnoreCase(other.name); }

    public abstract String getCategory();
    public abstract String getDetails();
    public abstract void updateDetails(Scanner sc);

    class EventStatistics {
        public double getOccupancyRate() {
            if (capacity == 0) return 0.0;
            return (registered * 100.0) / capacity;
        }
        public String getStatus() {
            double rate = getOccupancyRate();
            if (rate >= 90) return "Almost Full";
            if (rate >= 50) return "Filling Up";
            return "Open";
        }
    }

    public EventStatistics getStatistics() { return new EventStatistics(); }

    public void display() {
        System.out.printf("[%d] %s (%s)%n  Date: %s | Venue: %s%n  Registered: %d/%d | %s%n",
            id, name, getCategory(), date, venue, registered, capacity, getDetails());
    }
}

class Hackathon extends Event {
    private String theme;
    private int teamSize;
    private String prizePool;

    public Hackathon(int id, String name, String date, String venue, int capacity,
                     String theme, int teamSize, String prizePool) {
        super(id, name, date, venue, capacity);
        this.theme = theme;
        this.teamSize = teamSize;
        this.prizePool = prizePool;
    }

    @Override public String getCategory() { return "Hackathon"; }
    @Override public String getDetails() { return String.format("Theme: %s | Team Size: %d | Prize: %s", theme, teamSize, prizePool); }

    @Override
    public void updateDetails(Scanner sc) {
        System.out.print("New Theme (blank to keep): ");
        String t = sc.nextLine(); if (!t.isEmpty()) theme = t;
        System.out.print("New Team Size (blank to keep): ");
        String ts = sc.nextLine(); if (!ts.isEmpty()) {
            try { teamSize = Integer.parseInt(ts); } catch (NumberFormatException ignored) {}
        }
        System.out.print("New Prize Pool (blank to keep): ");
        String p = sc.nextLine(); if (!p.isEmpty()) prizePool = p;
    }
}

class Fest extends Event {
    private String festType;
    private int days;

    public Fest(int id, String name, String date, String venue, int capacity,
                String festType, int days) {
        super(id, name, date, venue, capacity);
        this.festType = festType;
        this.days = days;
    }

    @Override public String getCategory() { return "Fest"; }
    @Override public String getDetails() { return String.format("Type: %s | Duration: %d days", festType, days); }

    @Override
    public void updateDetails(Scanner sc) {
        System.out.print("New Fest Type (blank to keep): ");
        String t = sc.nextLine(); if (!t.isEmpty()) festType = t;
        System.out.print("New Duration (days) (blank to keep): ");
        String d = sc.nextLine(); if (!d.isEmpty()) {
            try { days = Integer.parseInt(d); } catch (NumberFormatException ignored) {}
        }
    }
}

class Seminar extends Event {
    private String speaker;
    private String topic;

    public Seminar(int id, String name, String date, String venue, int capacity,
                   String speaker, String topic) {
        super(id, name, date, venue, capacity);
        this.speaker = speaker;
        this.topic = topic;
    }

    @Override public String getCategory() { return "Seminar"; }
    @Override public String getDetails() { return String.format("Speaker: %s | Topic: %s", speaker, topic); }

    @Override
    public void updateDetails(Scanner sc) {
        System.out.print("New Speaker (blank to keep): ");
        String s = sc.nextLine(); if (!s.isEmpty()) speaker = s;
        System.out.print("New Topic (blank to keep): ");
        String t = sc.nextLine(); if (!t.isEmpty()) topic = t;
    }
}

class SportsEvent extends Event {
    private String sportType;

    public SportsEvent(int id, String name, String date, String venue, int capacity, String sportType) {
        super(id, name, date, venue, capacity);
        this.sportType = sportType;
    }

    @Override public String getCategory() { return "Sports"; }
    @Override public String getDetails() { return "Sport: " + sportType; }

    @Override
    public void updateDetails(Scanner sc) {
        System.out.print("New Sport Type (blank to keep): ");
        String s = sc.nextLine(); if (!s.isEmpty()) sportType = s;
    }
}

class Committee {
    private String position;
    private String memberName;
    private String contact;

    public Committee(String position, String memberName, String contact) {
        this.position = position;
        this.memberName = memberName;
        this.contact = contact;
    }

    public void display() { System.out.printf("   %s: %s (%s)%n", position, memberName, contact); }
}

class ClubEvent extends Event {
    private String clubName;

    public ClubEvent(int id, String name, String date, String venue, int capacity, String clubName) {
        super(id, name, date, venue, capacity);
        this.clubName = clubName;
    }

    @Override public String getCategory() { return "Club Event"; }
    @Override public String getDetails() { return "Club: " + clubName; }

    @Override
    public void updateDetails(Scanner sc) {
        System.out.print("New Club Name (blank to keep): ");
        String s = sc.nextLine(); if (!s.isEmpty()) clubName = s;
    }
}

class Club {
    private static int clubCounter = 0;
    private int id;
    private String name;
    private String description;
    private ArrayList<Committee> committee;
    private LinkedList<ClubEvent> events;

    public Club(String name, String description) {
        this.id = ++clubCounter;
        this.name = name;
        this.description = description;
        this.committee = new ArrayList<>();
        this.events = new LinkedList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void addMember(Committee m) { committee.add(m); }
    public void addEvent(ClubEvent e) { events.addFirst(e); }

    public void display() {
        System.out.printf("[%d] %s - %s%n", id, name, description);
        if (!committee.isEmpty()) {
            System.out.println(" Committee:");
            for (Committee c : committee) c.display();
        }
        if (!events.isEmpty()) {
            System.out.println(" Events:");
            for (ClubEvent e : events) System.out.printf("   - %s (%s)%n", e.getName(), e.getDate());
        }
    }

    public ArrayList<Committee> getCommittee() { return committee; }
    public LinkedList<ClubEvent> getEvents() { return events; }
}

class EventManager {
    private ArrayList<Event> allEvents;
    private ArrayList<Hackathon> hackathons;
    private ArrayList<Fest> fests;
    private ArrayList<Seminar> seminars;
    private ArrayList<SportsEvent> sports;
    private LinkedList<Club> clubs;
    private HashMap<Integer,String> registrations;

    public EventManager() {
        allEvents = new ArrayList<>();
        hackathons = new ArrayList<>();
        fests = new ArrayList<>();
        seminars = new ArrayList<>();
        sports = new ArrayList<>();
        clubs = new LinkedList<>();
        registrations = new HashMap<>();
    }

    public void add(Event e) {
        allEvents.add(e);
        if (e instanceof Hackathon) hackathons.add((Hackathon)e);
        else if (e instanceof Fest) fests.add((Fest)e);
        else if (e instanceof Seminar) seminars.add((Seminar)e);
        else if (e instanceof SportsEvent) sports.add((SportsEvent)e);
    }

    public boolean delete(int id) {
        Event e = find(id);
        if (e != null) {
            allEvents.remove(e);
            if (e instanceof Hackathon) hackathons.remove(e);
            else if (e instanceof Fest) fests.remove(e);
            else if (e instanceof Seminar) seminars.remove(e);
            else if (e instanceof SportsEvent) sports.remove(e);
            Event.decrementTotal();
            return true;
        }
        return false;
    }

    public Event find(int id) {
        for (Event e : allEvents) if (e.getId() == id) return e;
        return null;
    }

    public void addClub(Club c) { clubs.add(c); }
    public Club findClub(int id) {
        for (Club c : clubs) if (c.getId() == id) return c;
        return null;
    }

    public List<Hackathon> getHackathons() { return hackathons; }
    public List<Fest> getFests() { return fests; }
    public List<Seminar> getSeminars() { return seminars; }
    public List<SportsEvent> getSports() { return sports; }
    public List<Club> getClubs() { return clubs; }
    public List<Event> getAllEvents() { return allEvents; }

    public void sortEventsByCapacityDesc() {
        Collections.sort(allEvents, new Comparator<Event>() {
            @Override
            public int compare(Event e1, Event e2) {
                return Integer.compare(e2.getCapacity(), e1.getCapacity());
            }
        });
    }

    public String getStatistics() {
        int total = Event.getTotalEvents();
        int reg = 0, cap = 0;
        for (Event e : allEvents) { reg += e.getRegistered(); cap += e.getCapacity(); }
        double occ = cap>0 ? (reg * 100.0 / cap) : 0.0;
        return String.format("Total events: %d | Registered total: %d | Total capacity: %d | Overall occupancy: %.1f%%",
                total, reg, cap, occ);
    }

    public void registerToEvent(int id, String participant) {
        Event e = find(id);
        if (e != null && e.register(participant)) registrations.put(id, participant);
    }
}

public class CampusEventsCore {
    private static EventManager manager = new EventManager();
    private static Scanner sc = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        seedSampleData();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: manageHackathons(); break;
                case 2: manageFests(); break;
                case 3: manageSeminars(); break;
                case 4: manageSports(); break;
                case 5: manageClubs(); break;
                case 6: viewAllEvents(); break;
                case 7: System.out.println("\n" + manager.getStatistics()); break;
                case 0: running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Hackathons");
        System.out.println("2. Fests");
        System.out.println("3. Seminars");
        System.out.println("4. Sports Events");
        System.out.println("5. Clubs");
        System.out.println("6. View All Events");
        System.out.println("7. Statistics");
        System.out.println("0. Exit");
    }

    private static void manageHackathons() {
        while (true) {
            System.out.println("\n--- Hackathon Menu ---");
            System.out.println("1. Add  2. View  3. Update  4. Delete  5. Register  0. Back");
            int c = readInt("Choice: ");
            if (c == 1) addHackathon();
            else if (c == 2) viewList(manager.getHackathons());
            else if (c == 3) updateEventPrompt();
            else if (c == 4) deleteEventPrompt();
            else if (c == 5) registerPrompt();
            else if (c == 0) return;
        }
    }

    private static void manageFests() {
        while (true) {
            System.out.println("\n--- Fest Menu ---");
            System.out.println("1. Add  2. View  3. Update  4. Delete  5. Register  0. Back");
            int c = readInt("Choice: ");
            if (c == 1) addFest();
            else if (c == 2) viewList(manager.getFests());
            else if (c == 3) updateEventPrompt();
            else if (c == 4) deleteEventPrompt();
            else if (c == 5) registerPrompt();
            else if (c == 0) return;
        }
    }

    private static void manageSeminars() {
        while (true) {
            System.out.println("\n--- Seminar Menu ---");
            System.out.println("1. Add  2. View  3. Update  4. Delete  5. Register  0. Back");
            int c = readInt("Choice: ");
            if (c == 1) addSeminar();
            else if (c == 2) viewList(manager.getSeminars());
            else if (c == 3) updateEventPrompt();
            else if (c == 4) deleteEventPrompt();
            else if (c == 5) registerPrompt();
            else if (c == 0) return;
        }
    }

    private static void manageSports() {
        while (true) {
            System.out.println("\n--- Sports Menu ---");
            System.out.println("1. Add  2. View  3. Update  4. Delete  5. Register  0. Back");
            int c = readInt("Choice: ");
            if (c == 1) addSportsEvent();
            else if (c == 2) viewList(manager.getSports());
            else if (c == 3) updateEventPrompt();
            else if (c == 4) deleteEventPrompt();
            else if (c == 5) registerPrompt();
            else if (c == 0) return;
        }
    }

    private static void manageClubs() {
        while (true) {
            System.out.println("\n--- Clubs Menu ---");
            System.out.println("1. Add Club  2. View Clubs  3. Add Member  4. Add Club Event  0. Back");
            int c = readInt("Choice: ");
            if (c == 1) addClub();
            else if (c == 2) viewClubs();
            else if (c == 3) addCommitteeMember();
            else if (c == 4) addClubEvent();
            else if (c == 0) return;
        }
    }

    private static void addHackathon() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Date: "); String date = sc.nextLine();
        System.out.print("Venue: "); String venue = sc.nextLine();
        int cap = readInt("Capacity: ");
        System.out.print("Theme: "); String theme = sc.nextLine();
        int team = readInt("Team Size: ");
        System.out.print("Prize Pool: "); String prize = sc.nextLine();
        manager.add(new Hackathon(nextId++, name, date, venue, cap, theme, team, prize));
        System.out.println("Hackathon added.");
    }

    private static void addFest() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Date: "); String date = sc.nextLine();
        System.out.print("Venue: "); String venue = sc.nextLine();
        int cap = readInt("Capacity: ");
        System.out.print("Fest Type: "); String type = sc.nextLine();
        int days = readInt("Days: ");
        manager.add(new Fest(nextId++, name, date, venue, cap, type, days));
        System.out.println("Fest added.");
    }

    private static void addSeminar() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Date: "); String date = sc.nextLine();
        System.out.print("Venue: "); String venue = sc.nextLine();
        int cap = readInt("Capacity: ");
        System.out.print("Speaker: "); String spk = sc.nextLine();
        System.out.print("Topic: "); String topic = sc.nextLine();
        manager.add(new Seminar(nextId++, name, date, venue, cap, spk, topic));
        System.out.println("Seminar added.");
    }

    private static void addSportsEvent() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Date: "); String date = sc.nextLine();
        System.out.print("Venue: "); String venue = sc.nextLine();
        int cap = readInt("Capacity: ");
        System.out.print("Sport Type: "); String sport = sc.nextLine();
        manager.add(new SportsEvent(nextId++, name, date, venue, cap, sport));
        System.out.println("Sports event added.");
    }

    private static void updateEventPrompt() {
        int id = readInt("Enter Event ID to update: ");
        Event e = manager.find(id);
        if (e == null) { System.out.println("Event not found."); return; }
        System.out.print("New Name (blank to keep): "); String nm = sc.nextLine(); if (!nm.isEmpty()) e.setName(nm);
        System.out.print("New Date (blank to keep): "); String dt = sc.nextLine(); if (!dt.isEmpty()) e.setDate(dt);
        System.out.print("New Venue (blank to keep): "); String vn = sc.nextLine(); if (!vn.isEmpty()) e.setVenue(vn);
        e.updateDetails(sc);
        System.out.println("Updated.");
    }

    private static void deleteEventPrompt() {
        int id = readInt("Enter Event ID to delete: ");
        if (manager.delete(id)) System.out.println("Deleted.");
        else System.out.println("Not found.");
    }

    private static void registerPrompt() {
        int id = readInt("Event ID to register for: ");
        Event e = manager.find(id);
        if (e == null) { System.out.println("Event not found."); return; }
        System.out.print("Your name: "); String name = sc.nextLine();
        if (e.register(name)) {
            manager.registerToEvent(id, name);
            System.out.println("Registered successfully.");
        } else System.out.println("Event full.");
    }

    private static void addClub() {
        System.out.print("Club Name: "); String name = sc.nextLine();
        System.out.print("Description: "); String desc = sc.nextLine();
        Club c = new Club(name, desc);
        manager.addClub(c);
        System.out.println("Club added with ID: " + c.getId());
    }

    private static void addCommitteeMember() {
        viewClubs();
        int id = readInt("Club ID: ");
        Club c = manager.findClub(id);
        if (c == null) { System.out.println("Club not found."); return; }
        System.out.print("Position: "); String pos = sc.nextLine();
        System.out.print("Member Name: "); String mem = sc.nextLine();
        System.out.print("Contact: "); String con = sc.nextLine();
        c.addMember(new Committee(pos, mem, con));
        System.out.println("Member added.");
    }

    private static void addClubEvent() {
        viewClubs();
        int id = readInt("Club ID: ");
        Club c = manager.findClub(id);
        if (c == null) { System.out.println("Club not found."); return; }
        System.out.print("Event Name: "); String name = sc.nextLine();
        System.out.print("Date: "); String date = sc.nextLine();
        System.out.print("Venue: "); String venue = sc.nextLine();
        int cap = readInt("Capacity: ");
        ClubEvent ce = new ClubEvent(nextId++, name, date, venue, cap, c.getName());
        c.addEvent(ce);
        manager.add(ce);
        System.out.println("Club event added.");
    }

    private static <T extends Event> void viewList(Collection<T> list) {
        if (list.isEmpty()) System.out.println("None found.");
        else for (T e : list) e.display();
    }

    private static void viewAllEvents() {
        List<Event> all = manager.getAllEvents();
        if (all.isEmpty()) { System.out.println("No events."); return; }
        Collections.sort(all);
        for (Event e : all) e.display();
    }

    private static void viewClubs() {
        List<Club> clubs = manager.getClubs();
        if (clubs.isEmpty()) { System.out.println("No clubs."); return; }
        for (Club c : clubs) c.display();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.nextLine();
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static void seedSampleData() {
        manager.add(new Hackathon(nextId++, "AI Innovation Challenge", "2024-12-15", "Tech Lab A", 100, "AI", 4, "$5000"));
        manager.add(new Hackathon(nextId++, "Web Dev Sprint", "2024-12-20", "Computer Center", 80, "Full Stack", 3, "$3000"));
        manager.add(new Fest(nextId++, "TechFest 2024", "2024-12-10", "Main Auditorium", 500, "Technical & Cultural", 3));
        manager.add(new Fest(nextId++, "Cultural Carnival", "2025-01-05", "Open Ground", 1000, "Cultural", 2));
        manager.add(new Seminar(nextId++, "Future of Cloud Computing", "2024-12-08", "Seminar Hall 1", 150, "Dr. Sarah Johnson", "Cloud Architecture"));
        manager.add(new Seminar(nextId++, "Entrepreneurship Workshop", "2024-12-12", "Conference Room", 100, "Mr. Raj Malhotra", "Startup Fundamentals"));
        manager.add(new SportsEvent(nextId++, "Inter-College Cricket", "2024-12-18", "Sports Complex", 200, "Cricket"));
        manager.add(new SportsEvent(nextId++, "Basketball Tournament", "2024-12-22", "Indoor Stadium", 150, "Basketball"));

        Club codingClub = new Club("Coding Club", "Programming and Development");
        codingClub.addMember(new Committee("President", "Alex Kumar", "alex@campus.edu"));
        codingClub.addEvent(new ClubEvent(nextId++, "Code Sprint", "2024-12-25", "Lab 3", 50, "Coding Club"));
        manager.addClub(codingClub);
    }
}