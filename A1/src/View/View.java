package View;
import Controller.Controller;
import Exceptions.InputException;
import Model.IVehicle;

import java.util.Scanner;

public class View {
    private final Controller controller;

    public View(Controller controller){
        this.controller=controller;
    }

    private void printMenu(){
        System.out.println("=====MAIN MENU=====");
        System.out.println("1. Add vehicle");
        System.out.println("2. Remove vehicle");
        System.out.println("3. Display all");
        System.out.println("4. Display red vehicles");
        System.out.println("0. Exit");

    }

    private void addMenu() throws InputException{
        System.out.println("===ADD MENU===");
        System.out.println("TYPE:");
        System.out.println("1. Car");
        System.out.println("2. Motorcycle");
        System.out.println("3. Bike");
        int type=-1;

        while(type==-1) {
            try {
                Scanner readType = new Scanner(System.in);
                type = readType.nextInt();
            } catch (Exception e) {
//                System.out.println("Invalid type");
                throw new InputException("Invalid type");
            }
        }

        if(type<1 || type>3){
            throw new InputException("Invalid type");
//            System.out.println("Invalid type");
        }
        else{
            System.out.println("BRAND:");
            Scanner readBrand = new Scanner(System.in);
            String brand = readBrand.nextLine();
            System.out.println("ID/PLATE:");
            Scanner readID = new Scanner(System.in);
            String id = readID.nextLine();
            System.out.println("COLOR:");
            Scanner readColor = new Scanner(System.in);
            String color = readColor.nextLine();
            this.controller.add(type, brand, id, color);
        }

//        System.out.println(this.controller.getSize());

    }

    private void removeMenu() throws InputException {

        if(this.controller.getSize() != 0) {
            System.out.println("===REMOVE MENU===");
            System.out.println("INDEX OF VEHICLE TO REMOVE: ");
            int index;
            try {
                Scanner readIndex = new Scanner(System.in);
                index = readIndex.nextInt();
            } catch (Exception e) {
                throw new InputException("Invalid index");
            }
//            System.out.println("Invalid index");
//
//        }
            if (index > this.controller.getSize() || index < 1) {
                throw new InputException("Index not valid");
            } else {
                this.controller.remove(index-1);
            }
        } else {
            throw new InputException("Nothing to remove");
        }
    }

    private void displayAll(){
//        for(IVehicle vehicle : this.controller.getAll()){
//            System.out.println(vehicle.toString());
//        }
        for(int i=0; i<this.controller.getSize(); i++){
            IVehicle vehicle = this.controller.getAll()[i];
            System.out.println(vehicle.toString());
        }
    }

    private void displayRed(){
//        for(IVehicle vehicle : this.controller.getRed()){
//            System.out.println(vehicle.toString());
//        }
        for(int i=0; i<this.controller.getRed().length-1; i++){
            IVehicle vehicle = this.controller.getRed()[i];
            if(vehicle != null) {
                System.out.println(vehicle.toString());
            }
        }
    }

    public void start() {

        while (true) {
            try {
                this.printMenu();
                int option;
                try {
                    Scanner readOption = new Scanner(System.in);
                    option = readOption.nextInt();
                } catch(Exception e){
                    throw new InputException("Invalid option");
                }

                if (option == 1) {
                    this.addMenu();
                } else if (option == 2) {
                    this.removeMenu();
                } else if (option == 3) {
                    this.displayAll();
                } else if (option == 4) {
                    displayRed();
                } else if (option == 0) {
                    return;
                } else {
//                throw new InputException("Invalid option");
                    System.out.println("Invalid option");
                }

            } catch(InputException e) {
                System.out.println(e.getMessage());
            }

        }
    }
}
