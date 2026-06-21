import java.io.*;
import java.util.*;
// Abstract class
abstract class Vehicle {
 protected String number;
 protected String type;
 protected int hours;
 public Vehicle(String number, String type, int hours) {
 this.number = number;
 this.type = type;
 this.hours = hours;
 }
 abstract double calculateFee();
}
class Car extends Vehicle {
 public Car(String number, int hours) {
 super(number, "Car", hours);
 }
 @Override
 double calculateFee() {
 return hours * 50;
 }
}
class Bike extends Vehicle {
 public Bike(String number, int hours) {
 super(number, "Bike", hours);
 }
 @Override
 double calculateFee() {
 return hours * 20;
 }
}
class ParkingSystem {
 private List<Vehicle> vehicles = new ArrayList<>();
 private Scanner sc = new Scanner(System.in);
 private final String FILE_NAME = "parking.txt";
 public ParkingSystem() {
 loadFromFile();
 }
 public void parkVehicle(Vehicle v) {
 vehicles.add(v);
 System.out.println("✓ Vehicle Parked Successfully!");
 }
 public void removeVehicle(String number) {
 Iterator<Vehicle> it = vehicles.iterator();
 while (it.hasNext()) {
 Vehicle v = it.next();
 if (v.number.equalsIgnoreCase(number)) {
 double fee = v.calculateFee();
 System.out.println("\n===== Payment Details =====");
 System.out.println("Vehicle Type: " + v.type);
 System.out.println("Vehicle Number: " + v.number);
 System.out.println("Parking Hours: " + v.hours);
 System.out.println("Total Fee: Rs. " + fee);
 System.out.println("============================\n");
 if (processPayment(fee)) {
 it.remove();
 System.out.println("✓ Vehicle Removed Successfully!");
 } else {
 System.out.println("✗ Payment Failed! Vehicle still parked.");
 }
 return;
 }
 }
 System.out.println("✗ Vehicle Not Found!");
 }
 private boolean processPayment(double fee) {
 System.out.println("Select Payment Method:");
 System.out.println("1. Cash");
 System.out.println("2. Card");
 System.out.println("3. EasyPaisa");
 System.out.print("Enter Choice (1-3): ");
 int choice = -1;
 try {
 choice = sc.nextInt();
 sc.nextLine(); // Buffer clear کریں
 } catch (InputMismatchException e) {
 System.out.println("✗ Invalid Input!");
 sc.nextLine();
 return false;
 }
 switch (choice) {
 case 1:
 System.out.println("✓ Cash Received: Rs. " + fee);
 System.out.println("✓ Payment Successful!");
 return true;
 case 2:
 System.out.print("Enter Card Number (16 digits): ");
 String cardNum = sc.nextLine();
 if (cardNum.length() == 16 && cardNum.matches("\\d+")) {
 System.out.println("✓ Card Payment Successful!");
 return true;
 } else {
 System.out.println("✗ Invalid Card Number!");
 return false;
 }
 case 3:
 System.out.print("Enter EasyPaisa Number (11 digits): ");
 String easyPaisaNum = sc.nextLine();
 if (easyPaisaNum.length() == 11 && easyPaisaNum.matches("\\d+")) {
 System.out.println("✓ EasyPaisa Payment Successful!");
 return true;
 } else {
 System.out.println("✗ Invalid EasyPaisa Number!");
 return false;
 }
 default:
 System.out.println("✗ Invalid Payment Method!");
 return false;
 }
 }
 public void showVehicles() {
 if (vehicles.isEmpty()) {
 System.out.println("No Vehicles Parked.");
 return;
 }
 System.out.println("\n===== Parked Vehicles =====");
 int count = 1;
 for (Vehicle v : vehicles) {
 System.out.println(count + ". " + v.type + " | Number: " + v.number +
 " | Hours: " + v.hours + " | Fee: Rs. " + v.calculateFee());
 count++;
 }
 System.out.println("===========================\n");
 }
 public void saveToFile() {
 try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
 for (Vehicle v : vehicles) {
 pw.println(v.type + "," + v.number + "," + v.hours);
 }
 System.out.println("✓ Data Saved Successfully!");
 } catch (IOException e) {
 System.out.println("✗ Error saving file: " + e.getMessage());
 }
 }
 public void loadFromFile() {
 File file = new File(FILE_NAME);
 if (!file.exists()) {
 return;
 }
 try (BufferedReader br = new BufferedReader(new FileReader(file))) {
 String line;
 while ((line = br.readLine()) != null) {
 String[] data = line.split(",");
 if (data.length == 3) {
 String type = data[0];
 String number = data[1];
 int hours = Integer.parseInt(data[2]);
 if (type.equalsIgnoreCase("Car")) {
 vehicles.add(new Car(number, hours));
 } else if (type.equalsIgnoreCase("Bike")) {
 vehicles.add(new Bike(number, hours));
 }
 }
 }
 if (!vehicles.isEmpty()) {
 System.out.println("✓ Data Loaded Successfully!");
 }
 } catch (IOException e) {
 System.out.println("✗ Error loading file: " + e.getMessage());
 }
 }
 public int getTotalVehicles() {
 return vehicles.size();
 }
}
public class ParkingSystem_Main {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 ParkingSystem system = new ParkingSystem();
 System.out.println("╔════════════════════════════╗");
 System.out.println("║ Welcome to Parking System ║");
 System.out.println("╚════════════════════════════╝\n");
 while (true) {
 System.out.println("\n===== Main Menu =====");
 System.out.println("1. Park Vehicle");
 System.out.println("2. Remove Vehicle (Payment)");
 System.out.println("3. Show Parked Vehicles");
 System.out.println("4. Total Vehicles: " + system.getTotalVehicles());
 System.out.println("5. Exit");
 System.out.print("Enter Your Choice (1-5): ");
 int choice = -1;
 try {
 choice = sc.nextInt();
 sc.nextLine(); // Buffer clear کریں
 } catch (InputMismatchException e) {
 System.out.println("✗ Invalid Input! Please enter a number.");
 sc.nextLine();
 continue;
 }
 switch (choice) {
 case 1:
 parkNewVehicle(sc, system);
 break;
 case 2:
 System.out.print("Enter Vehicle Number to Remove: ");
 String number = sc.nextLine();
 if (number.trim().isEmpty()) {
 System.out.println("✗ Vehicle number cannot be empty!");
 } else {
 system.removeVehicle(number);
 }
 break;
 case 3:
 system.showVehicles();
 break;
 case 4:
 System.out.println("Total Vehicles Parked: " + system.getTotalVehicles()); 
 break;
 case 5:
 system.saveToFile();
 System.out.println("✓ Thank you for using Parking System!");
 System.out.println("✓ Exiting...");
 sc.close();
 System.exit(0);
 break;
 default:
 System.out.println("✗ Invalid Choice! Please select 1-5.");
 }
 }
 }
 private static void parkNewVehicle(Scanner sc, ParkingSystem system) {
 System.out.print("Enter Vehicle Type (car/bike): ");
 String type = sc.nextLine();
 if (!type.equalsIgnoreCase("car") && !type.equalsIgnoreCase("bike")) {
 System.out.println("✗ Invalid Type! Only 'car' or 'bike' allowed.");
 return;
 }
 System.out.print("Enter Vehicle Number: ");
 String number = sc.nextLine();
 if (number.trim().isEmpty()) {
 System.out.println("✗ Vehicle number cannot be empty!");
 return;
 }
 System.out.print("Enter Parking Hours: ");
 int hours = -1;
 try {
 hours = sc.nextInt();
 sc.nextLine(); // Buffer clear کریں
 if (hours <= 0) {
 System.out.println("✗ Hours must be greater than 0!");
 return;
 }
 if (type.equalsIgnoreCase("car")) {
 system.parkVehicle(new Car(number, hours));
 } else if (type.equalsIgnoreCase("bike")) {
 system.parkVehicle(new Bike(number, hours));
 }
 } catch (InputMismatchException e) {
 System.out.println("✗ Invalid Hours! Please enter a valid number.");
 sc.nextLine();
 }
 }
}