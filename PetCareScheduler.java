import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.regex.Pattern;
import java.time.format.ResolverStyle;




public class PetCareScheduler {
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+?[0-9]{7,15}$");
    private static Scanner sc = new Scanner(System.in);
    private static HashMap<String, Pet> Pets = new HashMap<>();

    public static void main(String[] args) {
        loadPetsFromFile();
        boolean running = true;
        while (running && sc.hasNextLine()) {
            System.out.println("\n=== Pet Care Scheduler ===");
            System.out.println("1. Register Pets");
            System.out.println("2. Schedule appointments");
            System.out.println("3. Store data");
            System.out.println("4. Display records");
            System.out.println("5. Generate Reports");
            System.out.println("6. Save and Exit");
            System.out.println("Choose an option: ");

            String choice = sc.nextLine().trim();
            if(choice.isEmpty()){
                continue;
            }
            switch (choice) {
                case "1":
                    registerPet();
                    break;
                case "2":
                    ScheduleAppointments();
                    break;
                case "3":
                    savePetsToFile();
                    break;
                case "4":
                    displayMenu();
                    break;
                case "5":
                    generateReports();
                    break;
                case "6":
                    running = false;
                    System.out.println("Exiting Application.");
                    break;
                default:
                    System.out.println("Invalid Option!");
            }
        }

    }

    private static String readRequired(String prompt, String fieldName){
        while(true){
            System.out.println(prompt);
            String input = sc.nextLine().trim();
            if(!input.isEmpty()){
                return input;
            }
            System.out.println("Error: " + fieldName + " is required");
        }
    }

    private static void registerPet(){
        System.out.println("Enter Pet ID: ");
        String id = sc.nextLine().trim();
        if(id.isEmpty()){
            System.out.println("Error: Pet id cannot be empty");
            return;
        }


        if(Pets.containsKey(id)){
            System.out.println("Error: Pet ID already exists.");
            return;
        }


        String name = readRequired("Enter the Pet name: ", "Pet Name");


        String species = readRequired("Enter the Pet species: ", "Pet Species");


        int age  = 0;
        while (true) {
            try {
                System.out.println("Enter Pet age:- ");
                age = Integer.parseInt(sc.nextLine().trim());
                if (age <= 0) {
                    throw new IllegalArgumentException();

                }
                break;

            } catch (NumberFormatException e) {
                System.out.println("Invalid age. Must be a positive number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid age. Must be a positive number.");
            }
        }


        String Ownername = readRequired("Enter the Owner name: ", "Owner Name");


        String Contactinfo;
        while(true){
            System.out.println("Enter the Contact number (7-15 digits, optional +): ");
            String input = sc.nextLine().trim().replaceAll("[\\s-]", "");
            if(PHONE_PATTERN.matcher(input).matches()){
                Contactinfo = input;
                break;
            }

            System.out.println("Invalid Contact number. Example: +971501234567");
        }

        Pet pet = new Pet(id, name, species, age, Ownername, Contactinfo);
        Pets.put(id, pet);

        System.out.println("Pet registered successfully on " + pet.getRegistrationDate());
    }


    private static void ScheduleAppointments(){
        System.out.println("Enter Pet ID: ");
        String id = sc.nextLine().trim();
        if(id.isEmpty()){
            System.out.println("Error: Pet id cannot be empty");
            return;
        }

        Pet pet = Pets.get(id);
        if(pet == null){
            System.out.println("Pet id not found");
            return;
        }

        System.out.println("Enter Appointment Type : (Grooming, Neutering, Spaying, Boarding, Dental Scaling)");
        String type = sc.nextLine().trim();
        if(!(List.of("Grooming", "Neutering", "Spaying", "Boarding", "Dental Scaling").contains(type))){
            System.out.println("Unknown Appointment type:- ");
            return;
        }

        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("HH:mm");

        LocalDate Dateofappointment;
        while(true){
            System.out.println("Enter date for Appointment (dd/MM/yyyy):-");
            String date = sc.nextLine().trim();
            try{
                Dateofappointment = LocalDate.parse(date, formatter1);
                if(Dateofappointment.isBefore(LocalDate.now())){
                    System.out.println("Date cannot be in the Past");
                    continue;
                }
                break;
            } catch(DateTimeParseException e){
                System.out.println("Invalid date. Use dd/MM/yyyy and a real date, e.g. 25/12/2026");
            }
        }

        LocalTime Timeofappointment;
        while(true){
            System.out.println("Enter time for Appointment(HH:mm):-");
            String time = sc.nextLine().trim();
            try{
                Timeofappointment = LocalTime.parse(time, formatter2);
                if(Dateofappointment.isBefore(LocalDate.now()) && Timeofappointment.isBefore(LocalTime.now())){
                    System.out.println("Time cannot be in the past");
                    continue;
                }
                break;
            } catch(DateTimeParseException e){
                System.out.println("Invalid time. Use 24-hour HH:mm, e.g. 09:30 or 14:00");
            }
        }

        System.out.println("Enter additional notes (Optional) :-");
        String notes = sc.nextLine();

        Appointment appointment;
        if(notes == null || notes.trim().isEmpty()){
            appointment = new Appointment(type, Dateofappointment, Timeofappointment);
        } else {
            appointment = new Appointment(type, Dateofappointment, Timeofappointment, notes.trim());
        }

        pet.addAppointment(appointment);

        System.out.println("Appointment Added!");
    }


    private static boolean savePetsToFile(){
        try{
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("Petappointment.ser"));
            objectOutputStream.writeObject(Pets);
            System.out.println("Data saved Successfully");
            objectOutputStream.close();
        }
        catch (IOException e){
            System.out.println("Error saving data: " + e.getMessage());
            return false;
        }
        return true;
    }

    private static void loadPetsFromFile(){
        try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("Petappointment.ser"))){

            Pets =  (HashMap<String, Pet>) objectInputStream.readObject();
            System.out.println("Successfully loaded household data.");
        }catch (FileNotFoundException e){
            System.out.println("No file found. Starting fresh");
        }catch (IOException | ClassNotFoundException e){
            new File("Petappointment.ser").renameTo(new File("Petappointment.ser.bak"));
            System.out.println("Error loading data: " + e.getMessage());
        }



    }

    private static void displayPetdata(){
        if(Pets.isEmpty()){
            System.out.println("No pets registered.");
            return;
        }
        System.out.println("\n Registered Pets: ");

        for(Map.Entry<String, Pet> entry: Pets.entrySet()){
            Pet pet = entry.getValue();

            System.out.println("Pet ID:- " + entry.getKey() +
                    ", Name:- " + pet.getName() +
                    ", Species:- " + pet.getSpecies() +
                    ", Age:- " + pet.getAge() +
                    ", Owner:- " + pet.getOwnerName() +
                    ", Contact:- " + pet.getContactInfo() +
                    ", Registration Date:- " + pet.getRegistrationDate());

            if(pet.getAppointments().isEmpty()){
                System.out.println("    No appointments scheduled.");
            } else {
                System.out.println("    Appointments:");
                for(Appointment a : pet.getAppointments()){
                    System.out.println("    " + a);
                }
            }
            System.out.println();
        }
    }


    private static void generateReports(){
        if(Pets.isEmpty()){
            System.out.println("No Pets Registered");
            return;
        }

        LocalDate today = LocalDate.now();
        LocalDate nextWeek = today.plusDays(7);
        LocalDate sixMonthsAgo = today.minusMonths(6);
        List<String> vetTypes = List.of("Neutering", "Spaying", "Dental Scaling");


        System.out.println("\n==== Pets with upcoming appointments (next 7 days) ====\n");
        boolean anyUpcoming = false;

        for(Pet pet : Pets.values()){
            boolean headerPrinted = false;

            for(Appointment appointment : pet.getAppointments()){
                LocalDate date = appointment.getDate();
                if(!date.isBefore(today) && !date.isAfter(nextWeek)){
                    if(!headerPrinted){
                        System.out.println("Pet: " + pet.getName() + " (ID: " + pet.getPetId() + ", Owner: " + pet.getOwnerName() + ")");
                        headerPrinted = true;
                        anyUpcoming = true;
                    }
                    System.out.println("    " + appointment);
                }
            }
        }
        if(!anyUpcoming){
            System.out.println("No upcoming appointments in the next 7 days.");
        }


        System.out.println("\n==== Pets overdue for a vet visit (none in last 6 months) ====\n");
        boolean anyOverdue = false;

        for(Pet pet : Pets.values()){
            boolean recentVetVisit = false;

            for(Appointment appointment : pet.getAppointments()){
                LocalDate date = appointment.getDate();
                if(vetTypes.contains(appointment.getAppointment_type())
                        && !date.isBefore(sixMonthsAgo) && !date.isAfter(today)){
                    recentVetVisit = true;
                    break;
                }
            }

            if(!recentVetVisit){
                System.out.println("Pet: " + pet.getName() + " (ID: " + pet.getPetId()
                        + ", Owner: " + pet.getOwnerName() + ", Contact: " + pet.getContactInfo() + ")");
                anyOverdue = true;
            }
        }
        if(!anyOverdue){
            System.out.println("No pets are overdue for a vet visit.");
        }
    }

    private static void displayMenu(){
        System.out.println("\n1. All Registered Pets");
        System.out.println("2. Appointments for a specific pet");
        System.out.println("3. Upcoming appointments (all pets)");
        System.out.println("4. Past appointment history");
        System.out.println("Choose: ");
        String choice = sc.nextLine().trim();
        switch(choice){
            case "1":
                displayPetdata();
                break;
            case "2":
                displayPetAppointments();
                break;
            case "3":
                displayUpcomingAppointments();
                break;
            case "4":
                displayPastAppointments();
                break;
            default:
                System.out.println("Invalid Option!");
        }
    }

    private static void displayPetAppointments(){
        System.out.println("Enter the Pet ID: ");
        String id = sc.nextLine().trim();
        Pet pet = Pets.get(id);
        if(pet == null){
            System.out.println("Pet ID not found");
            return;
        }
        if(pet.getAppointments().isEmpty()){
            System.out.println("No Appointments");
            return;
        }
        for(Appointment a: pet.getAppointments()){
            System.out.println(" " + a);
        }
    }

    private static void displayUpcomingAppointments(){
        LocalDate today = LocalDate.now();
        LocalTime nowTime = LocalTime.now();
        boolean found = false;

        for (Pet pet : Pets.values()) {
            if (pet.getAppointments() != null) {
                for (Appointment a : pet.getAppointments()) {
                    if (a.getDate().isAfter(today) ||
                            (a.getDate().equals(today) && a.getTime().isAfter(nowTime))) {
                        System.out.println(pet.getName() + ": " + a);
                        found = true;
                    }
                }
            }
        }
        if (!found) System.out.println("No upcoming appointments.");
    }

    private static void displayPastAppointments(){
        LocalDate today = LocalDate.now();
        LocalTime nowTime = LocalTime.now();
        boolean found = false;

        for (Pet pet : Pets.values()) {
            if (pet.getAppointments() != null) {
                for (Appointment a : pet.getAppointments()) {
                    if (a.getDate().isBefore(today) ||
                            (a.getDate().equals(today) && a.getTime().isBefore(nowTime))) {
                        System.out.println(pet.getName() + ": " + a);
                        found = true;
                    }
                }
            }
        }
        if (!found) System.out.println("No past appointments.");
    }



}
