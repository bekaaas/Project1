package app;

import domain.*;
import exception.EntityNotFoundException;
import exception.ValidationException;
import repository.*;
import service.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static UserRole role;
    private static Agent currentAgent;
    private static Client currentClient;

    public static void main(String[] args) {

        AgentRepository agentRepo = new InMemoryAgentRepository();
        ClientRepository clientRepo = new InMemoryClientRepository();
        PropertyRepository propertyRepo = new InMemoryPropertyRepository();
        ApplicationRepository appRepo = new InMemoryApplicationRepository();
        DealRepository dealRepo = new InMemoryDealRepository();


        AgentService agentService = new AgentService(agentRepo);
        ClientService clientService = new ClientService(clientRepo);
        PropertyService propertyService = new PropertyService(propertyRepo);
        ApplicationService applicationService = new ApplicationService(appRepo);
        FavoriteService favoriteService = new FavoriteService();
        DealService dealService = new DealService(dealRepo, propertyService);

        seedDemo(agentService, clientService, propertyService);

        login(agentService, clientService);

        while (true) {
            try {
                printHeader();

                if (role == UserRole.AGENT) printAgentMenu();
                else printClientMenu();

                String choice = sc.nextLine().trim();

                if (choice.equals("0")) {
                    System.out.println("Bye!");
                    return;
                }

                if (choice.equals("99")) {
                    switchRole(agentService, clientService);
                    continue;
                }

                if (choice.equals("98")) {
                    depositBalance();
                    continue;
                }

                if (role == UserRole.AGENT) {
                    handleAgent(choice, agentService, clientService, propertyService, applicationService, dealService);
                } else {
                    handleClient(choice, propertyService, clientService, favoriteService, applicationService);
                }

                System.out.println();

            } catch (ValidationException | EntityNotFoundException ex) {
                System.out.println("ERROR: " + ex.getMessage());
                System.out.println();
            } catch (Exception ex) {
                System.out.println("UNEXPECTED ERROR: " + ex.getMessage());
                System.out.println();
            }
        }
    }


    private static void login(AgentService agentService, ClientService clientService) {
        System.out.println("Hey buddy, welcome!");
        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();
        if (name.isBlank()) throw new ValidationException("Name is empty");

        role = askRole();

        if (role == UserRole.AGENT) {
            currentAgent = agentService.getOrCreateByName(name);
            currentClient = null;
        } else {
            currentClient = clientService.getOrCreateByName(name);
            currentAgent = null;
        }

        System.out.println("Logged in: " + name + " as " + role);
        System.out.println();
    }

    private static UserRole askRole() {
        while (true) {
            System.out.print("Who are you? (1=AGENT, 2=CLIENT): ");
            String x = sc.nextLine().trim();
            if (x.equals("1")) return UserRole.AGENT;
            if (x.equals("2")) return UserRole.CLIENT;
            System.out.println("Please enter 1 or 2.");
        }
    }

    private static void switchRole(AgentService agentService, ClientService clientService) {
        System.out.println("=== SWITCH ROLE ===");
        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();
        if (name.isBlank()) throw new ValidationException("Name is empty");

        role = (role == UserRole.AGENT) ? UserRole.CLIENT : UserRole.AGENT;

        if (role == UserRole.AGENT) {
            currentAgent = agentService.getOrCreateByName(name);
            currentClient = null;
        } else {
            currentClient = clientService.getOrCreateByName(name);
            currentAgent = null;
        }

        System.out.println("Role changed to: " + role);
        System.out.println();
    }

    private static void depositBalance() {
        if (role == UserRole.AGENT) {
            System.out.print("Deposit amount: ");
            double amt = Double.parseDouble(sc.nextLine().trim());
            currentAgent.deposit(amt);
            System.out.println("New balance: " + currentAgent.getBalance());
        } else {
            System.out.print("Deposit amount: ");
            double amt = Double.parseDouble(sc.nextLine().trim());
            currentClient.deposit(amt);
            System.out.println("New balance: " + currentClient.getBalance());
        }
    }



    private static void printHeader() {
        System.out.println("==========================================");
        if (role == UserRole.AGENT) {
            System.out.println("Role: AGENT | " + currentAgent);
        } else {
            System.out.println("Role: CLIENT | " + currentClient);
        }
        System.out.println("98) Deposit balance | 99) Switch role | 0) Exit");
        System.out.println("==========================================");
    }

    private static void printAgentMenu() {
        System.out.println("=== AGENT MENU ===");
        System.out.println("1) Add property (create)");
        System.out.println("2) List all properties");
        System.out.println("3) Update property price");
        System.out.println("4) Update property status");
        System.out.println("5) Delete property");
        System.out.println("6) Assign me as responsible agent");
        System.out.println("7) View NEW applications");
        System.out.println("8) Approve application + reserve property");
        System.out.println("9) Reject application");
        System.out.println("10) Complete deal (BUY/RENT) for client");
        System.out.println("11) Archive property (only SOLD/RENTED)");
        System.out.print("Choose: ");
    }

    private static void printClientMenu() {
        System.out.println("=== CLIENT MENU ===");
        System.out.println("1) View catalog (ACTIVE/RESERVED)");
        System.out.println("2) Search by filters (city/district/price/rooms)");
        System.out.println("3) Add to favorites");
        System.out.println("4) Remove from favorites");
        System.out.println("5) Show my favorites");
        System.out.println("6) Create application (VIEWING/BUY/RENT)");
        System.out.println("7) Show all applications");
        System.out.print("Choose: ");
    }


    private static void handleAgent(String choice,
                                    AgentService agentService,
                                    ClientService clientService,
                                    PropertyService propertyService,
                                    ApplicationService applicationService,
                                    DealService dealService) {

        switch (choice) {
            case "1" -> agentAddProperty(propertyService);
            case "2" -> prettyListProperties(propertyService.getAll());
            case "3" -> {
                int id = askInt("Property id: ");
                double price = askDouble("New price: ");
                propertyService.updatePrice(id, price);
                System.out.println("Updated.");
            }
            case "4" -> {
                int id = askInt("Property id: ");
                System.out.print("Status (ACTIVE/RESERVED/SOLD/RENTED/ARCHIVED): ");
                PropertyStatus st = PropertyStatus.valueOf(sc.nextLine().trim().toUpperCase());
                propertyService.updateStatus(id, st);
                System.out.println("Updated.");
            }
            case "5" -> {
                int id = askInt("Property id: ");
                propertyService.delete(id);
                System.out.println("Deleted.");
            }
            case "6" -> {
                int id = askInt("Property id: ");
                propertyService.assignAgent(id, currentAgent.getId());
                currentAgent.assignProperty(id);
                System.out.println("Assigned. agentId=" + currentAgent.getId());
            }
            case "7" -> {
                List<Application> all = applicationService.getAll();
                System.out.println("=== NEW APPLICATIONS ===");
                all.stream().filter(a -> a.getStatus() == ApplicationStatus.NEW).forEach(System.out::println);
            }
            case "8" -> {
                int appId = askInt("Application id: ");
                Application app = applicationService.getById(appId);

                applicationService.approve(appId);
                propertyService.reserve(app.getPropertyId(), app.getClientId());

                System.out.println("Approved + Reserved propertyId=" + app.getPropertyId() + " for clientId=" + app.getClientId());
            }
            case "9" -> {
                int appId = askInt("Application id: ");
                applicationService.reject(appId);
                System.out.println("Rejected.");
            }
            case "10" -> {
                int propertyId = askInt("Property id: ");
                int clientId = askInt("Client id: ");
                Client client = clientService.getById(clientId);

                System.out.print("Deal type (BUY/RENT): ");
                DealType type = DealType.valueOf(sc.nextLine().trim().toUpperCase());

                double finalPrice = askDouble("Final price: ");

                Deal deal = dealService.completeDeal(propertyId, client, currentAgent, type, finalPrice);
                System.out.println("COMPLETED: " + deal);
                System.out.println("Client balance now: " + client.getBalance());
                System.out.println("Agent balance now: " + currentAgent.getBalance());
            }
            case "11" -> {
                int propertyId = askInt("Property id: ");
                propertyService.archive(propertyId);
                System.out.println("Archived.");
            }
            default -> System.out.println("Unknown option");
        }
    }

    private static void handleClient(String choice,
                                     PropertyService propertyService,
                                     ClientService clientService,
                                     FavoriteService favoriteService,
                                     ApplicationService applicationService) {

        switch (choice) {
            case "1" -> {
                List<Property> list = propertyService.getAll().stream()
                        .filter(p -> p.getStatus() == PropertyStatus.ACTIVE || p.getStatus() == PropertyStatus.RESERVED)
                        .toList();
                prettyListProperties(list);
            }
            case "2" -> {
                System.out.print("City (or empty): ");
                String city = sc.nextLine().trim();
                System.out.print("District (or empty): ");
                String district = sc.nextLine().trim();

                System.out.print("Min price (or empty): ");
                String minP = sc.nextLine().trim();
                System.out.print("Max price (or empty): ");
                String maxP = sc.nextLine().trim();

                System.out.print("Min rooms (or empty): ");
                String minR = sc.nextLine().trim();
                System.out.print("Max rooms (or empty): ");
                String maxR = sc.nextLine().trim();

                Double minPrice = minP.isBlank() ? null : Double.parseDouble(minP);
                Double maxPrice = maxP.isBlank() ? null : Double.parseDouble(maxP);
                Integer minRooms = minR.isBlank() ? null : Integer.parseInt(minR);
                Integer maxRooms = maxR.isBlank() ? null : Integer.parseInt(maxR);

                List<Property> found = propertyService.search(city, district, minPrice, maxPrice, minRooms, maxRooms);
                prettyListProperties(found);
            }
            case "3" -> {
                int propertyId = askInt("Property id: ");
                favoriteService.addToFavorites(currentClient, propertyId);
                System.out.println("Added to favorites.");
            }
            case "4" -> {
                int propertyId = askInt("Property id: ");
                favoriteService.removeFromFavorites(currentClient, propertyId);
                System.out.println("Removed from favorites.");
            }
            case "5" -> {
                System.out.println("=== MY FAVORITES ===");
                for (int pid : currentClient.getFavoritePropertyIds()) {
                    try {
                        System.out.println(propertyService.getById(pid));
                    } catch (Exception ex) {
                        System.out.println("Property not found anymore: id=" + pid);
                    }
                }
            }
            case "6" -> {
                int propertyId = askInt("Property id: ");
                System.out.print("Application type (VIEWING/BUY/RENT): ");
                ApplicationType type = ApplicationType.valueOf(sc.nextLine().trim().toUpperCase());

                Application app = applicationService.create(propertyId, currentClient.getId(), type);
                currentClient.addApplication(app.getId());


                Property p = propertyService.getById(propertyId);
                p.addApplicationId(app.getId());





                propertyForceUpdate(propertyService, p);

                System.out.println("Application created: " + app);
            }
            case "7" -> {
                System.out.println("=== ALL APPLICATIONS ===");
                applicationService.getAll().forEach(System.out::println);
            }
            default -> System.out.println("Unknown option");
        }
    }



    private static void prettyListProperties(List<Property> list) {
        if (list.isEmpty()) {
            System.out.println("No properties.");
            return;
        }

        System.out.println("ID | TYPE | TITLE | CITY | DISTRICT | ROOMS | AREA | PRICE | STATUS | AGENT | RESERVED_CLIENT");
        System.out.println("---------------------------------------------------------------------------------------------------------");
        for (Property p : list) {
            System.out.printf(
                    "%d | %s | %s | %s | %s | %d | %.1f | %.2f | %s | %s | %s%n",
                    p.getId(),
                    p.getType(),
                    shortText(p.getTitle(), 16),
                    p.getAddress().getCity(),
                    shortText(p.getAddress().getDistrict(), 10),
                    p.getRooms(),
                    p.getArea(),
                    p.getPrice(),
                    p.getStatus(),
                    p.getResponsibleAgentId() == null ? "-" : p.getResponsibleAgentId(),
                    p.getReservedClientId() == null ? "-" : p.getReservedClientId()
            );
        }
    }

    private static String shortText(String s, int max) {
        if (s == null) return "";
        if (s.length() <= max) return s;
        return s.substring(0, max - 3) + "...";
    }



    private static void agentAddProperty(PropertyService propertyService) {
        int id = askInt("Property id (int): ");

        System.out.print("Type (APARTMENT/HOUSE/OFFICE): ");
        PropertyType type = PropertyType.valueOf(sc.nextLine().trim().toUpperCase());

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("City: ");
        String city = sc.nextLine();
        System.out.print("District: ");
        String district = sc.nextLine();
        System.out.print("Street: ");
        String street = sc.nextLine();
        System.out.print("House: ");
        String house = sc.nextLine();

        double area = askDouble("Area: ");
        int rooms = askInt("Rooms: ");
        double price = askDouble("Price: ");

        Address address = new Address(city, district, street, house);
        Property property = new Property(id, type, title, address, area, rooms, price);


        property.setResponsibleAgentId(currentAgent.getId());
        currentAgent.assignProperty(id);


        System.out.print("Add photo ref (or empty to skip): ");
        String ph = sc.nextLine().trim();
        if (!ph.isBlank()) property.addPhoto(ph);

        propertyService.add(property);
        System.out.println("Added.");
    }



    private static int askInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(sc.nextLine().trim());
    }

    private static double askDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(sc.nextLine().trim());
    }





    private static void propertyForceUpdate(PropertyService propertyService, Property p) {

        propertyService.updatePrice(p.getId(), p.getPrice());

        propertyService.updateStatus(p.getId(), p.getStatus());


    }

    private static void seedDemo(AgentService agentService,
                                 ClientService clientService,
                                 PropertyService propertyService) {

        Agent a1 = agentService.getOrCreateByName("Agent One");

        Client c1 = clientService.getOrCreateByName("Client One");
        c1.deposit(50000000);   // это нормально

        Property p1 = new Property(1, PropertyType.APARTMENT, "1-room apartment",
                new Address("Almaty", "Bostandyk", "Abay", "10"), 35, 1, 20000000);
        p1.setResponsibleAgentId(a1.getId());

        Property p2 = new Property(2, PropertyType.HOUSE, "House with garden",
                new Address("Astana", "Yesil", "Turan", "55"), 120, 4, 45000000);
        p2.setResponsibleAgentId(a1.getId());

        propertyService.add(p1);
        propertyService.add(p2);
    }
}

