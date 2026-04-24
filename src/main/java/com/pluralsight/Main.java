package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Vehicle [] vehicleInfo = new Vehicle[20];
        vehicleInfo [0] = new Vehicle(101121, "Ford Explorer", "Red", 45000, 13500);
        vehicleInfo [1] = new Vehicle(101122, "Toyota Camry","Blue", 60000, 11000);
        vehicleInfo [2] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700);
        vehicleInfo [3] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500);
        vehicleInfo [4] = new Vehicle(101125, "Subaru Outback","Green", 55000,14500);
        vehicleInfo [5] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000,16000);


        int listAllVehicles;
        int findVehiclesByMakeModel;
        int findVehiclesByPrice;
        int findVehiclesByColor;
        int addAVehicle;
        int command;

        do {
            System.out.println("What do you want to do?");
            System.out.println("  1 - List all vehicles");
            System.out.println("  2 - Search by make/model");
            System.out.println("  3 - Search by price range");
            System.out.println("  4 - Search by color");
            System.out.println("  5 - Add a vehicle");
            System.out.println("  6 - Quit");
            System.out.println("Enter your command: ");
            command = scanner.nextInt();

            switch (command) {
                case 1:
                    listAllVehicles(vehicleInfo);
                    break;
                case 2:
                    findVehiclesByMakeModel(scanner,vehicleInfo);
                    break;
                case 3:
                    findVehiclesByPrice();
                case 4:
                    findVehiclesByColor();
                case 5:
                    addAVehicle(vehicleInfo,101127 ,"Chevrolet Excape" ,"Green",10000,15000);
                    System.out.println("Vehicle added.");
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;

            }
        }
        while(command!=6);

    }
    public static void listAllVehicles(Vehicle [] vehicleInfo) {
        for(Vehicle vehicle : vehicleInfo) {
            if(vehicle != null) {
                infoDisplay(vehicle);
            }

        }

    }
    public static void findVehiclesByMakeModel(Scanner scanner, Vehicle [] vehicleInfo) {
        System.out.println("Enter vehicle make and model: ");
        scanner.nextLine();
        String makeModel = scanner.nextLine();
          for(Vehicle vehicle : vehicleInfo) {
              if(vehicle != null) {
                  if (makeModel.equals(vehicle.getMakeModel())) {
                      infoDisplay(vehicle);
                  }
              }
          }

    }
    public static void findVehiclesByPrice() {

    }
    public static void findVehiclesByColor() {

    }
    public static void addAVehicle(Vehicle [] vehicleInfo, long VehicleId, String makeMode, String color, int odometerReading, float price) {
        for(int index = 0; index < vehicleInfo.length; index++) {
            if(vehicleInfo[index] == null) {  //checking if vehicle ID in index is equal to 0
                vehicleInfo [index] = new Vehicle (VehicleId, makeMode, color, odometerReading, price);  //adding in vehicle info to empty spot

                return;
            }
        }
        System.out.println("Vehicle info full! Can't add new vehicle.");     //only runs if return statement above doesn't get triggered

    }

    public static void infoDisplay(Vehicle vehicle ) {
        System.out.println("Vehicle ID: " + vehicle.getVehicleId());
        System.out.println("Make/Model: " + vehicle.getMakeModel());
        System.out.println("Color: " + vehicle.getColor());
        System.out.println("Odometer Reading: " + vehicle.getOdometerReading());
        System.out.println("Price: " + vehicle.getPrice());

    }

}
