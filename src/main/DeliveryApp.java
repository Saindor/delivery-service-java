package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackables = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(50);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(30);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(40);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    reportTracking();
                    break;
                case 5:
                    showBoxContents();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор Команды, выберите из существующих (1,2,3,4,5,0)!");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 - Добавить посылку");
        System.out.println("2 - Отправить все посылки");
        System.out.println("3 - Посчитать стоимость доставки");
        System.out.println("4 - Обновить трекинг");
        System.out.println("5 - Показать содержимое коробки");
        System.out.println("0 - Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        System.out.println("Какой тип посылки вы хотите отправить?");
        System.out.println("1 - Стандартная, 2 - Хрупкая, 3 - Скоропортящаяся.");
        int type = Integer.parseInt(scanner.nextLine());

        System.out.print("Описание: ");
        String description = scanner.nextLine();
        System.out.println("Вес посылки в кг: ");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("Адрес доставки: ");
        String address = scanner.nextLine();
        System.out.println("Дата отправки (номер дня): ");
        int sendDay = Integer.parseInt(scanner.nextLine());

        switch (type){
            case 1:
                StandardParcel standart = new StandardParcel(description,weight,address,sendDay);
                allParcels.add(standart);
                standardBox.addParcel(standart);
                break;
            case 2:
                FragileParcel fragile = new FragileParcel(description,weight,address,sendDay);
                allParcels.add(fragile);
                trackables.add(fragile);
                fragileBox.addParcel(fragile);
                break;
            case 3:
                System.out.println("Срок хранения продукта (дней): ");
                int expiryDate =  Integer.parseInt(scanner.nextLine());
                PerishableParcel expiry = new PerishableParcel(description,weight,address,sendDay,expiryDate);
                allParcels.add(expiry);
                perishableBox.addParcel(expiry);
                break;
            default:
                System.out.println("Такой тип команды не существует, выберите из существующих (1,2,3)!");
        }
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels){
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int total = 0;
        for (Parcel parcel : allParcels){
            total += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки составляет: " + total);
    }

    private static void reportTracking(){
        System.out.println("Введите новое местоположение: ");
        String location = scanner.nextLine();
        for (Trackable t : trackables){
            t.reportStatus(location);
        }
    }

    private static void showBoxContents(){
        System.out.println("Какого типа посылку вы хотите посмотреть?");
        System.out.println("1 - Стандартная, 2 - Хрупкая, 3 - Скоропортящаяся.");
        int parcelType = Integer.parseInt(scanner.nextLine());

        switch (parcelType){
            case 1:
                 for (StandardParcel parcel : standardBox.getAllParcels()){
                     System.out.println(parcel.getDescription());
                 }
                 break;
            case 2:
                for (FragileParcel parcel : fragileBox.getAllParcels()){
                    System.out.println(parcel.getDescription());
                }
                break;
            case 3:
                for (PerishableParcel parcel : perishableBox.getAllParcels()){
                    System.out.println(parcel.getDescription());
                }
                break;
            default:
                System.out.println("Такой тип команды не существует, выберите из существующих (1,2,3)!");
        }
    }

}
